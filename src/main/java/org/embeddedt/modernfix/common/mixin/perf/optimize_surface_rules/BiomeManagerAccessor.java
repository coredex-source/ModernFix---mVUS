//? if <26.4 {
package org.embeddedt.modernfix.common.mixin.perf.optimize_surface_rules;

import net.minecraft.world.level.biome.BiomeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//? if >=26.3 {
/*import net.minecraft.world.level.biome.BiomeResolver;
*///?}

@Mixin(BiomeManager.class)
public interface BiomeManagerAccessor {
    @Accessor("biomeZoomSeed")
    long mfix$getZoomSeed();

    @Accessor("noiseBiomeSource")
    //? if <26.3 {
    BiomeManager.NoiseBiomeSource mfix$getBiomeSource();
    //?} elif >=26.3 {
    /*BiomeResolver mfix$getBiomeSource();
    *///?}
}
//?}
