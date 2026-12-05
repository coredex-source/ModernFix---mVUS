package org.embeddedt.modernfix.screen;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.ModernFixClient;
import org.jetbrains.annotations.Nullable;

public class ModernFixDebugScreen {
    public static final DebugGroup MODERNFIX_DEBUG_GROUP = DebugGroup.Builder.titleless().build();
    public static final ResourceKey<DebugScreenEntry> MODERNFIX_ENTRY = ResourceKey.create(
            ClientRegistries.DEBUG_SCREEN_ENTRY,
            Identifier.fromNamespaceAndPath(ModernFix.MODID, "modernfix_info")
    );

    public static void register(WritableRegistry<DebugScreenEntry> registry) {
        Registry.register(registry, MODERNFIX_ENTRY, new ModernFixDebugEntry());
    }

    static class ModernFixDebugEntry implements DebugScreenEntry {
        @Override
        public void display(DebugScreenDisplayer displayer, @Nullable Level level, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
            displayer.addToGroup(MODERNFIX_DEBUG_GROUP, ModernFixClient.INSTANCE.brandingString);
        }

        @Override
        public boolean isAllowed(boolean reducedDebugInfo) {
            return true;
        }
    }
}
