package org.embeddedt.modernfix.fabric;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.core.ModernFixMixinPlugin;

import java.util.ArrayList;
import java.util.List;

public class MissingModWarnings {
    private record Warning(String modId, String translationKey, String message) {}

    private static final List<Warning> WARNINGS = List.of(
            new Warning("ferritecore", "modernfix.no_ferritecore", "FerriteCore is not installed. Memory usage will be very high.")
    );

    private static List<Warning> getActiveWarnings() {
        if (!ModernFixMixinPlugin.instance.isOptionEnabled("feature.warn_missing_perf_mods.Warnings")) {
            return List.of();
        }
        List<Warning> active = new ArrayList<>();
        for (Warning warning : WARNINGS) {
            if (!FabricLoader.getInstance().isModLoaded(warning.modId())) {
                active.add(warning);
            }
        }
        return active;
    }

    public static void logWarnings() {
        for (Warning warning : getActiveWarnings()) {
            ModernFix.LOGGER.warn(warning.message());
        }
    }

    public static Component getScreenMessage() {
        List<Warning> active = getActiveWarnings();
        if (active.isEmpty()) {
            return null;
        }
        var message = Component.empty();
        for (Warning warning : active) {
            message.append(Component.translatable(warning.translationKey())).append("\n\n");
        }
        message.append(Component.translatable("modernfix.perf_mod_warning"));
        return message;
    }
}
