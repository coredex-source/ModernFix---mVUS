package org.embeddedt.modernfix.common.mixin.feature.cause_lag_by_disabling_threads;

//? if >=26.1 {
import net.minecraft.TracingExecutor;
//?}
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

//? if <26.1 {
/*import java.util.concurrent.Executor;
*///?}
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Mixin(SectionRenderDispatcher.class)
@ClientOnlyMixin
public class ChunkRenderDispatcherMixin {
    //? if <26.1 {
    /*private static final Executor MFIX_CHUNK_BUILD_EXECUTOR = new ThreadPoolExecutor(1, computeNumThreads(), 0L, TimeUnit.SECONDS, new LinkedBlockingQueue<>());
    *///?} elif >=26.1 {
    private static final TracingExecutor MFIX_CHUNK_BUILD_EXECUTOR = new TracingExecutor(new ThreadPoolExecutor(1, computeNumThreads(), 0L, TimeUnit.SECONDS, new LinkedBlockingQueue<>()));
    //?}

    private static int computeNumThreads() {
       return Math.max(Math.min(Runtime.getRuntime().availableProcessors() / 4, 10), 1);
    }

    @ModifyVariable(method = "<init>*", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    //? if <26.1 {
    /*private static Executor replaceExecutor(Executor old) {
    *///?} elif >=26.1 {
    private static TracingExecutor replaceExecutor(TracingExecutor old) {
    //?}
        return MFIX_CHUNK_BUILD_EXECUTOR;
    }
}
