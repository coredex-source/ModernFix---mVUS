# ModernFix-mVUS

ModernFix-mVUS is a fork of ModernFix that will release Modernfix versions for any version that is not supported by the official mod. When the official mod updates to a specific minecraft version this fork will skip releasing that version.

This branch patches upstream's stonecutter branch to ease maintenance and builds Minecraft 26.2, 26.3 and 26.4.1.

## Downloads

- https://modrinth.com/mod/modernfix-mvus
- https://www.curseforge.com/minecraft/mc-mods/modernfix-mvus

## Building

For simple builds `./gradlew build` or  `./gradlew clean build` works. You do need Git and JDK 25 installed.


## Changing patches or contributing

1. Run `./gradlew applyPatches`.
2. Edit and commit code in `upstream/`. To change an existing patch, amend its commit by rebasing onto `upstream-base`.
3. Run `./gradlew rebuildPatches` and commit the changes in `patches/`.

#### For updating upstream:

1. Run `./gradlew updateUpstream` to pin the latest upstream commit.
2. Run `./gradlew applyPatches`. If a patch conflicts, resolve it in `upstream/` and run `git am --continue` there.
3. Run `./gradlew rebuildPatches`, then `./gradlew build`.
