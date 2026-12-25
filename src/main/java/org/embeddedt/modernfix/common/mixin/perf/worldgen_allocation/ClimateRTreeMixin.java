package org.embeddedt.modernfix.common.mixin.perf.worldgen_allocation;

import com.mojang.datafixers.util.Pair;
import net.minecraft.world.level.biome.Climate;
import org.embeddedt.modernfix.world.gen.ClimateRTreeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
//? if >=26.3 {
/*import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
*///?}

import java.util.List;

@Mixin(Climate.RTree.class)
public class ClimateRTreeMixin {
    /**
     * @author embeddedt
     * @reason Build the same tree as vanilla with far less sorting overhead and allocation
     */
    @Overwrite
    public static <T> Climate.RTree<T> create(List<Pair<Climate.ParameterPoint, T>> points) {
        if (points.isEmpty()) {
            throw new IllegalArgumentException("Need at least one value to build the search tree.");
        }
        return new Climate.RTree<>(ClimateRTreeBuilder.build(points));
    }
    //? if >=26.3 {
    /*@Inject(method = "create(Ljava/util/List;I)Lnet/minecraft/world/level/biome/Climate$RTree;", at = @At("HEAD"), cancellable = true)
    private static <T> void mfix$createWithChildrenPerNode(List<Pair<Climate.ParameterPoint, T>> points, int childrenPerNode, CallbackInfoReturnable<Climate.RTree<T>> cir) {
        if (childrenPerNode == 19 && !points.isEmpty()) {
            cir.setReturnValue(new Climate.RTree<>(ClimateRTreeBuilder.build(points)));
        }
    }
    *///?}
}
