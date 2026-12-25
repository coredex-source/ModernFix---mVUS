package org.embeddedt.modernfix.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
//? if <26.3 {
import net.minecraft.util.Util;
//?} elif >=26.3 {
/*import com.mojang.blaze3d.Blaze3D;
import java.net.URI;
*///?}

public class ModernFixConfigScreen extends Screen {
    private OptionList optionList;
    private Screen lastScreen;

    public boolean madeChanges = false;
    private Button doneButton, wikiButton;
    private double lastScrollAmount = 0;

    public ModernFixConfigScreen(Screen lastScreen) {
        super(Component.translatable("modernfix.config"));
        this.lastScreen = lastScreen;
    }

    @Override
    protected void init() {
        this.optionList = new OptionList(this, this.minecraft);
        this.optionList.setScrollAmount(lastScrollAmount);
        this.addWidget(this.optionList);
        //? if <26.3 {
        this.wikiButton = new Button.Builder(Component.translatable("modernfix.config.wiki"), (arg) -> {
            Util.getPlatform().openUri("https://github.com/embeddedt/ModernFix/wiki/Summary-of-Patches");
        //?} elif >=26.3 <26.4 {
        /*this.wikiButton = new Button.Builder(Component.translatable("modernfix.config.wiki"), (arg) -> {
            Blaze3D.openUri(URI.create("https://github.com/embeddedt/ModernFix/wiki/Summary-of-Patches"));
        *///?} elif >=26.4 {
        /*this.wikiButton = Button.builder(Component.translatable("modernfix.config.wiki"), (arg) -> {
            Blaze3D.openUri(URI.create("https://github.com/embeddedt/ModernFix/wiki/Summary-of-Patches"));
        *///?}
        }).pos(this.width / 2 - 155, this.height - 29).size(150, 20).build();
        //? if <26.4 {
        this.doneButton = new Button.Builder(CommonComponents.GUI_DONE, (arg) -> {
        //?} elif >=26.4 {
        /*this.doneButton = Button.builder(CommonComponents.GUI_DONE, (arg) -> {
        *///?}
            this.onClose();
        }).pos(this.width / 2 - 155 + 160, this.height - 29).size(150, 20).build();
        this.addRenderableWidget(this.wikiButton);
        this.addRenderableWidget(this.doneButton);
    }

    @Override
    public void onClose() {
        //? if <26.2 {
        this.minecraft.setScreen(lastScreen);
        //?} elif >=26.2 {
        /*this.minecraft.gui.setScreen(lastScreen);
        *///?}
    }

    @Override
    //? if <26.1 {
    /*public void render(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.optionList.render(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 8, 16777215);
    *///?} elif >=26.1 <26.4 {
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
        super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
        this.optionList.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.centeredText(this.font, this.title, this.width / 2, 8, -1);
    //?} elif >=26.4 {
    /*public void extractRenderState(GuiGraphicsExtractor guiGraphics) {
        super.extractRenderState(guiGraphics);
        this.optionList.extractRenderState(guiGraphics);
        guiGraphics.centeredText(this.font, this.title, this.width / 2, 8, -1);
    *///?}
        this.doneButton.setMessage(madeChanges ? Component.translatable("modernfix.config.done_restart") : CommonComponents.GUI_DONE);
    }

    public void setLastScrollAmount(double d) {
        this.lastScrollAmount = d;
    }
}
