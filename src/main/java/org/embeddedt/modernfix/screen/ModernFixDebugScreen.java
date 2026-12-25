//? if >=26.1 {
package org.embeddedt.modernfix.screen;

import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.ModernFixClient;
//? if <26.4 {
import org.embeddedt.modernfix.common.mixin.feature.branding.DebugScreenEntriesInvoker;
//?}
import org.jetbrains.annotations.Nullable;
//? if >=26.4 {
/*import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.ResourceKey;
*///?}

public class ModernFixDebugScreen {
    //? if <26.4 {
    public static final Identifier MODERNFIX_GROUP = Identifier.fromNamespaceAndPath(ModernFix.MODID, "modernfix_info");
    public static Identifier MODERNFIX_ENTRY = DebugScreenEntriesInvoker.mfix$register(
            MODERNFIX_GROUP,
            new ModernFixDebugEntry()
    //?} elif >=26.4 {
    /*public static final DebugGroup MODERNFIX_DEBUG_GROUP = DebugGroup.Builder.titleless().build();
    public static final ResourceKey<DebugScreenEntry> MODERNFIX_ENTRY = ResourceKey.create(
            ClientRegistries.DEBUG_SCREEN_ENTRY,
            Identifier.fromNamespaceAndPath(ModernFix.MODID, "modernfix_info")
    *///?}
    );
    //? if >=26.4 {
    /*public static void register(WritableRegistry<DebugScreenEntry> registry) {
        Registry.register(registry, MODERNFIX_ENTRY, new ModernFixDebugEntry());
    }
    *///?}

    static class ModernFixDebugEntry implements DebugScreenEntry {
        @Override
        public void display(DebugScreenDisplayer displayer, @Nullable Level level, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
            //? if <26.4 {
            displayer.addToGroup(MODERNFIX_GROUP, ModernFixClient.INSTANCE.brandingString);
            //?} elif >=26.4 {
            /*displayer.addToGroup(MODERNFIX_DEBUG_GROUP, ModernFixClient.INSTANCE.brandingString);
            *///?}
        }

        @Override
        public boolean isAllowed(boolean reducedDebugInfo) {
            return true;
        }
    }
}
//?}
