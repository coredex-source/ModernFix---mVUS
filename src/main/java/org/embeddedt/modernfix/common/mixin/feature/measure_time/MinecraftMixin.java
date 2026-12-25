package org.embeddedt.modernfix.common.mixin.feature.measure_time;

import net.minecraft.client.Minecraft;
//? if <26.2 {
import net.minecraft.client.gui.screens.Overlay;
//?}
import org.embeddedt.modernfix.ModernFixClient;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
//? if <26.2 {
import org.jetbrains.annotations.Nullable;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=26.2 {
/*import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Final;
*///?}


@Mixin(Minecraft.class)
@ClientOnlyMixin
public class MinecraftMixin {
    // TODO re-add datapack reload time measurement
    //? if <26.2 {
    @Shadow @Nullable public Overlay overlay;
    //?} elif >=26.2 {
    /*@Shadow @Final public Gui gui;
    *///?}

    @Inject(method = "tick", at = @At("HEAD"))
    private void onClientTick(CallbackInfo ci) {
        //? if <26.2 {
        if(this.overlay == null && ModernFixClient.INSTANCE != null) {
        //?} elif >=26.2 {
        /*if(this.gui.overlay() == null && ModernFixClient.INSTANCE != null) {
        *///?}
            ModernFixClient.INSTANCE.onGameLaunchFinish();
        }
    }

    @Inject(method = "doWorldLoad", at = @At("HEAD"))
    private void recordWorldLoadStart(CallbackInfo ci) {
        ModernFixClient.worldLoadStartTime = System.nanoTime();
    }
}
