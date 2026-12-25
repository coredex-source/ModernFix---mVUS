package org.embeddedt.modernfix;

import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.api.ModInitializer;
import net.minecraft.server.MinecraftServer;
import org.embeddedt.modernfix.fabric.MissingModWarnings;

import java.lang.ref.WeakReference;

public class ModernFixFabric implements ModInitializer, DedicatedServerModInitializer {
    public static ModernFix commonMod;
    public static WeakReference<MinecraftServer> theServer = new WeakReference<>(null);
    public static volatile boolean registryEventsFired = false;
    @Override
    public void onInitialize() {
        commonMod = new ModernFix();
        MissingModWarnings.logWarnings();

        // TODO: implement entity ID desync
    }

    @Override
    public void onInitializeServer() {
        registryEventsFired = true;
        ModernFix.runAuditIfRequested();
    }


}
