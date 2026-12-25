package org.embeddedt.modernfix.common.mixin.perf.dedicated_reload_executor;

//? if >=26.1 {
import net.minecraft.TracingExecutor;
//?}
import net.minecraft.client.Minecraft;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
//? if <26.1 {
/*import java.util.concurrent.ExecutorService;
*///?}

@Mixin(Minecraft.class)
@ClientOnlyMixin
public class MinecraftMixin {
    //? if <26.1 {
    /*@Redirect(method = { "<init>", "reloadResourcePacks(ZLnet/minecraft/client/Minecraft$GameLoadCookie;)Ljava/util/concurrent/CompletableFuture;" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Util;backgroundExecutor()Ljava/util/concurrent/ExecutorService;", ordinal = 0))
    private ExecutorService getResourceReloadExecutor() {
    *///?} elif >=26.1 <26.2 {
    @Redirect(method = { "<init>", "reloadResourcePacks(ZLnet/minecraft/client/Minecraft$GameLoadCookie;)Ljava/util/concurrent/CompletableFuture;" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Util;backgroundExecutor()Lnet/minecraft/TracingExecutor;", ordinal = 0))
    private TracingExecutor getResourceReloadExecutor() {
    //?} elif >=26.2 {
    /*@Redirect(method = { "<init>", "reloadResourcePacks(ZLnet/minecraft/client/GameLoadCookie;)Ljava/util/concurrent/CompletableFuture;" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Util;backgroundExecutor()Lnet/minecraft/TracingExecutor;", ordinal = 0))
    private TracingExecutor getResourceReloadExecutor() {
    *///?}
        return ModernFix.resourceReloadExecutor();
    }
}
