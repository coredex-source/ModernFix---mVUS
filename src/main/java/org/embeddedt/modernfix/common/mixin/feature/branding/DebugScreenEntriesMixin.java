//? if >=26.1 {
package org.embeddedt.modernfix.common.mixin.feature.branding;

import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
//? if <26.4 {
import net.minecraft.resources.Identifier;
//?}
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.screen.ModernFixDebugScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//? if >=26.4 {
/*import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

@ClientOnlyMixin
@Mixin(DebugScreenEntries.class)
public class DebugScreenEntriesMixin {
    //? if >=26.4 {
    /*@Inject(method = "bootstrap", at = @At("TAIL"))
    private static void registerModernFixEntry(WritableRegistry<DebugScreenEntry> registry, CallbackInfo ci) {
        ModernFixDebugScreen.register(registry);
    }
    *///?}
    @ModifyVariable(method = "<clinit>", at = @At(value = "STORE"), ordinal = 0)
    //? if <26.4 {
    private static Map<Identifier, DebugScreenEntryStatus> insertIntoDefaultProfile(Map<Identifier, DebugScreenEntryStatus> map) {
    //?} elif >=26.4 {
    /*private static Map<ResourceKey<DebugScreenEntry>, DebugScreenEntryStatus> insertIntoDefaultProfile(Map<ResourceKey<DebugScreenEntry>, DebugScreenEntryStatus> map) {
    *///?}
        // Map is immutable, so we need to build a new one with the added entry
        var stream = map.entrySet().stream();
        var new_map = Map.of(ModernFixDebugScreen.MODERNFIX_ENTRY, DebugScreenEntryStatus.IN_OVERLAY).entrySet().stream();

        return Stream.concat(stream, new_map).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
//?}
