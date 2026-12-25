package org.embeddedt.modernfix.common.mixin.bugfix.sprite_borders;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
//? if <26.1 {
/*import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.Gui;
*///?} elif >=26.1 <26.2 {
import net.minecraft.client.gui.contextualbar.ExperienceBarRenderer;
//?} elif >=26.2 {
/*import net.minecraft.client.gui.contextualbar.ExperienceBar;
*///?}

//? if <26.1 {
/*@Mixin(Gui.class)
*///?} elif >=26.1 <26.2 {
@Mixin(ExperienceBarRenderer.class)
//?} elif >=26.2 {
/*@Mixin(ExperienceBar.class)
*///?}
@ClientOnlyMixin
public class GuiMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    //? if <26.1 {
    /*@ModifyArg(
            method = "renderJumpMeter",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite("
                            + "Lnet/minecraft/resources/Identifier;IIIIIIII)V"
            ),
            index = 7
    )
    private int fixJumpBar(int originalWidth, @Local(ordinal = 0) float f) {
        return Mth.lerpDiscrete(f, 0, 182);
    }
    *///?}

    /**
     * @author embeddedt
     * @reason Fix experience bar rendering too many pixels when full
     */
    @ModifyArg(
            //? if <26.1 {
            /*method = "renderExperienceBar",
            *///?} elif >=26.1 {
            method = "extractBackground",
            //?}
            at = @At(
                    value = "INVOKE",
                    //? if <26.1 {
                    /*target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite("
                            + "Lnet/minecraft/resources/Identifier;IIIIIIII)V"
                    *///?} elif >=26.1 <26.3 {
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"
                    //?} elif >=26.3 <26.4 {
                    /*target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"
                    *///?} elif >=26.4 {
                    /*target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"
                    *///?}
            ),
            //? if <26.1 {
            /*index = 7
            *///?} elif >=26.1 {
            index = 8
            //?}
    )
    private int fixExperienceBar(int originalWidth) {
        return Mth.lerpDiscrete(this.minecraft.player.experienceProgress, 0, 182);
    }
}
