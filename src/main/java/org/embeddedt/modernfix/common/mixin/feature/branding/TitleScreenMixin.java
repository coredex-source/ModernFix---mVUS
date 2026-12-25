package org.embeddedt.modernfix.common.mixin.feature.branding;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.TitleScreen;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.platform.ModernFixPlatformHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TitleScreen.class)
@ClientOnlyMixin
public class TitleScreenMixin {
    @Unique
    private static String mfix$brandingLine;

    //? if <26.1 {
    /*@WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)I", ordinal = 0))
    private int mfix$addBranding(GuiGraphicsExtractor graphics, Font font, String text, int x, int y, int color, Operation<Integer> original) {
        graphics.drawString(font, mfix$getBrandingLine(), x, y - 10, color);
        return original.call(graphics, font, text, x, y, color);
    *///?} elif >=26.1 {
    @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)V", ordinal = 0))
    private void mfix$addBranding(GuiGraphicsExtractor graphics, Font font, String text, int x, int y, int color, Operation<Void> original) {
        graphics.text(font, mfix$getBrandingLine(), x, y - 10, color);
        original.call(graphics, font, text, x, y, color);
    //?}
    }

    @Unique
    private static String mfix$getBrandingLine() {
        if (mfix$brandingLine == null) {
            mfix$brandingLine = ModernFix.NAME + " " + ModernFixPlatformHooks.INSTANCE.getVersionString();
        }
        return mfix$brandingLine;
    }
}
