package org.embeddedt.modernfix;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.embeddedt.modernfix.core.ModernFixMixinPlugin;
import org.embeddedt.modernfix.duck.suspend_integrated_server_during_load.IDeferrableIntegratedServer;
import org.embeddedt.modernfix.fabric.MissingModWarnings;
import org.embeddedt.modernfix.fabric.datagen.RuntimeDatagen;
import org.embeddedt.modernfix.packet.ClientLoadFinishedPayload;

public class ModernFixClientFabric implements ClientModInitializer {
    public static ModernFixClient commonMod;
    private static boolean shownMissingModWarning;

    @Override
    public void onInitializeClient() {
        commonMod = new ModernFixClient();
        ModernFixFabric.registryEventsFired = true;

        if(FabricLoader.getInstance().isModLoaded("fabric-data-generation-api-v1")) {
            RuntimeDatagen.init();
        }

        if(ModernFixMixinPlugin.instance.isOptionEnabled("perf.suspend_integrated_server_during_load.IntegratedServerMixin")) {
            //? if <26.1 {
            /*PayloadTypeRegistry.playS2C().register(ClientLoadFinishedPayload.TYPE, ClientLoadFinishedPayload.STREAM_CODEC);
            *///?} elif >=26.1 {
            PayloadTypeRegistry.clientboundPlay().register(ClientLoadFinishedPayload.TYPE, ClientLoadFinishedPayload.STREAM_CODEC);
            //?}
            ClientPlayNetworking.registerGlobalReceiver(ClientLoadFinishedPayload.TYPE, (payload, context) -> {
                if (Minecraft.getInstance().getSingleplayerServer() instanceof IDeferrableIntegratedServer server) {
                    server.mfix$markClientLoadFinished();
                }
            });
        }

        Component missingModMessage = MissingModWarnings.getScreenMessage();
        if(missingModMessage != null) {
            ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
                if(screen instanceof TitleScreen && !shownMissingModWarning) {
                    shownMissingModWarning = true;
                    //? if <26.2 {
                    Minecraft.getInstance().schedule(() -> client.setScreen(new AlertScreen(() -> client.setScreen(screen), Component.literal("ModernFix"), missingModMessage)));
                    //?} elif >=26.2 {
                    /*Minecraft.getInstance().schedule(() -> client.gui.setScreen(new AlertScreen(() -> client.gui.setScreen(screen), Component.literal("ModernFix"), missingModMessage)));
                    *///?}
                }
            });
        }

        ModernFix.runAuditIfRequested();
    }
}
