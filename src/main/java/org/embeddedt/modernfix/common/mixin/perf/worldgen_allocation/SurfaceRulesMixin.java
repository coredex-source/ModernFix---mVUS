package org.embeddedt.modernfix.common.mixin.perf.worldgen_allocation;

//? if <26.3 {
import net.minecraft.world.level.levelgen.SurfaceRules;
//?}
import org.spongepowered.asm.mixin.Mixin;
//? if >=26.3 {
/*import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
*///?}

@Mixin(targets = {
        //? if <26.3 {
        "net/minecraft/world/level/levelgen/SurfaceRules$BiomeConditionSource$1BiomeCondition",
        "net/minecraft/world/level/levelgen/SurfaceRules$StoneDepthCheck$1StoneDepthCondition",
        "net/minecraft/world/level/levelgen/SurfaceRules$VerticalGradientConditionSource$1VerticalGradientCondition",
        "net/minecraft/world/level/levelgen/SurfaceRules$WaterConditionSource$1WaterCondition",
        "net/minecraft/world/level/levelgen/SurfaceRules$YConditionSource$1YCondition",
        //?} elif >=26.3 {
        /*"net/minecraft/world/level/levelgen/material/condition/BiomeCondition$1",
        "net/minecraft/world/level/levelgen/material/condition/StoneDepthCondition$1",
        "net/minecraft/world/level/levelgen/material/condition/VerticalGradientCondition$1",
        "net/minecraft/world/level/levelgen/material/condition/WaterCondition$1",
        "net/minecraft/world/level/levelgen/material/condition/YCondition$1",
        *///?}
})
//? if <26.3 {
public abstract class SurfaceRulesMixin extends SurfaceRules.LazyCondition {
    protected SurfaceRulesMixin(SurfaceRules.Context context) {
//?} elif >=26.3 {
/*public abstract class SurfaceRulesMixin extends MaterialRuleContext.LazyYCondition {
    protected SurfaceRulesMixin(MaterialRuleContext context) {
*///?}
        super(context);
    }

    /**
     * @author VoidsongDragonfly
     * @reason Replacing Vanilla's use of {@link SurfaceRules.LazyYCondition LazyYCondition} that causes performance
     * detriments due to unused caching behavior. The `lastUpdateY` field is updated every time the block position
     * changes (making the cache useful only within a single block), and the targeted condition objects are not interned
     * (meaning there is no caching happening anyway, as each instance uses its own cache).
     *
     */
    @Override
    public boolean test() {
        return compute();
    }
}
