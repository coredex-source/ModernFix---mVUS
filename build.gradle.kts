import java.io.ByteArrayOutputStream
import javax.inject.Inject

abstract class UpstreamTask : DefaultTask() {
    @get:Inject
    abstract val execOperations: ExecOperations

    @get:Internal
    abstract val upstreamDir: DirectoryProperty

    @get:Internal
    abstract val patchDir: DirectoryProperty

    @get:Internal
    abstract val settings: MapProperty<String, String>

    protected fun setting(name: String): String = settings.get().getValue(name)

    protected fun git(vararg args: String, dir: File = upstreamDir.get().asFile, check: Boolean = true): Int =
        execOperations.exec {
            workingDir(dir)
            commandLine("git", *args)
            isIgnoreExitValue = !check
        }.exitValue

    protected fun gitOutput(vararg args: String, dir: File = upstreamDir.get().asFile): String {
        val output = ByteArrayOutputStream()
        execOperations.exec {
            workingDir(dir)
            commandLine("git", *args)
            standardOutput = output
            errorOutput = ByteArrayOutputStream()
            isIgnoreExitValue = true
        }
        return output.toString(Charsets.UTF_8).trim()
    }

    protected fun patchFiles(): List<File> =
        patchDir.get().asFile.listFiles { file -> file.extension == "patch" }.orEmpty().sortedBy { it.name }

    protected fun hasPatchInProgress(): Boolean = upstreamDir.get().asFile.resolve(".git/rebase-apply").exists()
}

abstract class ApplyPatches : UpstreamTask() {
    @get:Internal
    abstract val force: Property<Boolean>

    @TaskAction
    fun apply() {
        val upstream = upstreamDir.get().asFile
        val commit = setting("upstream_commit")

        if (!upstream.resolve(".git").exists()) {
            git("clone", "--no-checkout", "--single-branch", "--branch", setting("upstream_branch"),
                "--config", "core.autocrlf=false", setting("upstream_url"), upstream.path, dir = upstream.parentFile)
        } else if (force.get()) {
            if (hasPatchInProgress()) {
                git("am", "--abort", check = false)
            }
        } else {
            val head = gitOutput("rev-parse", "HEAD")
            val saved = gitOutput("rev-parse", "--verify", "refs/mvus/saved")
            if (hasPatchInProgress() || head != saved || gitOutput("status", "--porcelain").isNotEmpty()) {
                throw GradleException(
                    "upstream/ has changes that are not saved in patches/. Commit them and run rebuildPatches, " +
                        "or run applyPatches -Pforce to discard them."
                )
            }
        }

        if (git("cat-file", "-e", "$commit^{commit}", check = false) != 0) {
            git("fetch", "origin", commit)
        }

        git("config", "user.name", setting("patch_author_name"))
        git("config", "user.email", setting("patch_author_email"))
        git("config", "commit.gpgSign", "false")
        git("checkout", "--quiet", "--force", "-B", "patched", commit)
        git("tag", "--force", "upstream-base", commit)

        val patches = patchFiles()
        if (patches.isNotEmpty() && git("am", "--3way", *patches.map { it.path }.toTypedArray(), check = false) != 0) {
            throw GradleException(
                "A patch did not apply. Resolve it in upstream/, run git am --continue there, then run rebuildPatches."
            )
        }
        git("update-ref", "refs/mvus/saved", "HEAD")
        logger.lifecycle("Applied ${patches.size} patches on top of $commit")
    }
}

abstract class RebuildPatches : UpstreamTask() {
    @TaskAction
    fun rebuild() {
        if (hasPatchInProgress()) {
            throw GradleException("Patches are still being applied in upstream/. Finish with git am --continue first.")
        }
        if (gitOutput("status", "--porcelain").isNotEmpty()) {
            throw GradleException("upstream/ has uncommitted changes. Commit them before rebuilding patches.")
        }
        if (gitOutput("rev-list", "--count", "upstream-base..HEAD").toIntOrNull() ?: 0 == 0) {
            throw GradleException("upstream/ has no commits on top of upstream-base.")
        }
        patchFiles().forEach { it.delete() }
        git("format-patch", "--quiet", "--no-stat", "--no-signature", "--no-numbered", "--zero-commit", "--full-index",
            "--output-directory", patchDir.get().asFile.path, "upstream-base..HEAD")
        git("update-ref", "refs/mvus/saved", "HEAD")
        logger.lifecycle("Wrote ${patchFiles().size} patches")
    }
}

abstract class UpdateUpstream : UpstreamTask() {
    @get:Internal
    abstract val propertiesFile: RegularFileProperty

    @TaskAction
    fun update() {
        val branch = setting("upstream_branch")
        val latest = gitOutput("ls-remote", setting("upstream_url"), "refs/heads/$branch", dir = patchDir.get().asFile)
            .substringBefore('\t')
        if (latest.isEmpty()) {
            throw GradleException("Could not find branch $branch in ${setting("upstream_url")}")
        }
        val file = propertiesFile.get().asFile
        file.writeText(file.readText().replace(Regex("(?m)^upstream_commit=.*$"), "upstream_commit=$latest"))
        logger.lifecycle("upstream_commit: ${setting("upstream_commit")} -> $latest")
    }
}

val upstream = layout.projectDirectory.dir("upstream")

tasks.withType<UpstreamTask>().configureEach {
    group = "patches"
    upstreamDir = upstream
    patchDir = layout.projectDirectory.dir("patches")
    settings = listOf("upstream_url", "upstream_branch", "upstream_commit", "patch_author_name", "patch_author_email")
        .associateWith { providers.gradleProperty(it).get() }
}

val applyPatches by tasks.registering(ApplyPatches::class) {
    description = "Checks out the pinned upstream commit in upstream/ and applies patches/ to it."
    force = providers.gradleProperty("force").map { it != "false" }.orElse(false)
}

tasks.register<RebuildPatches>("rebuildPatches") {
    description = "Regenerates patches/ from the commits in upstream/."
}

tasks.register<UpdateUpstream>("updateUpstream") {
    description = "Pins the latest commit of the upstream branch in gradle.properties."
    propertiesFile = layout.projectDirectory.file("gradle.properties")
}

val upstreamVersions = providers.gradleProperty("upstream_versions").get().split(",").map { it.trim() }

val buildUpstream by tasks.registering(Exec::class) {
    description = "Builds the patched project in upstream/ for every version in upstream_versions."
    if (!upstream.dir(".git").asFile.exists()) {
        dependsOn(applyPatches)
    }
    mustRunAfter(applyPatches)
    workingDir(upstream)
    val windows = System.getProperty("os.name").startsWith("Windows")
    val buildTasks = upstreamVersions.map { ":$it:build" }
    commandLine(if (windows) listOf("cmd", "/c", "gradlew.bat") + buildTasks else listOf("./gradlew") + buildTasks)
    val oldJars = files(upstreamVersions.map { upstream.dir("versions/$it/build/libs") }).asFileTree
    doFirst {
        oldJars.forEach { it.delete() }
    }
}

tasks.register<Exec>("publishMods") {
    group = "publishing"
    description = "Publishes the jars for every version in upstream_versions to Modrinth and CurseForge."
    if (!upstream.dir(".git").asFile.exists()) {
        dependsOn(applyPatches)
    }
    mustRunAfter(applyPatches, buildUpstream)
    workingDir(upstream)
    val windows = System.getProperty("os.name").startsWith("Windows")
    val publishTasks = upstreamVersions.map { ":$it:publishMods" }
    commandLine(if (windows) listOf("cmd", "/c", "gradlew.bat") + publishTasks else listOf("./gradlew") + publishTasks)
}

tasks.register<Delete>("clean") {
    group = "build"
    description = "Deletes the build directory."
    delete(layout.buildDirectory)
}

tasks.register<Copy>("build") {
    group = "build"
    description = "Builds the mod jar into build/libs."
    dependsOn(buildUpstream)
    upstreamVersions.forEach { version ->
        from(upstream.dir("versions/$version/build/libs")) {
            include("modernfix-neoforge-*.jar")
        }
    }
    into(layout.buildDirectory.dir("libs"))
}
