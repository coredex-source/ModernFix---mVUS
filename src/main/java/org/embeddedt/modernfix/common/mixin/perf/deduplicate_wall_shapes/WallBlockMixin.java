package org.embeddedt.modernfix.common.mixin.perf.deduplicate_wall_shapes;

//? if <26.1 {
/*import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

/^*
 * Most wall blocks use the default set of vanilla properties, and the default sizes for their shapes. This means
 * there is no need to reconstruct a separate VoxelShape instance for each wall, we can just repurpose the
 * same shape instances. To do this we can cache a mapping between a state (represented only as its prop->value map)
 * and the desired shape, and generate the BlockState->VoxelShape map from this for each block.
 ^/
@Mixin(WallBlock.class)
public abstract class WallBlockMixin extends Block {
    private static Map<ImmutableList<Float>, Pair<Map<Map<Property<?>, Comparable<?>>, VoxelShape>, StateDefinition<Block, BlockState>>> CACHE_BY_SHAPE_VALS = new HashMap<>();

    public WallBlockMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "makeShapes", at = @At("HEAD"), cancellable = true)
    private synchronized void useCachedShapeMap(float f1, float f2, float f3, float f4, float f5, float f6, CallbackInfoReturnable<Map<BlockState, VoxelShape>> cir) {
        ImmutableList<Float> key = ImmutableList.of(f1, f2, f3, f4, f5, f6);
        Pair<Map<Map<Property<?>, Comparable<?>>, VoxelShape>, StateDefinition<Block, BlockState>> cache = CACHE_BY_SHAPE_VALS.get(key);
        // require the properties to be identical
        if(cache == null || !cache.getSecond().getProperties().equals(this.stateDefinition.getProperties()))
            return;
        ImmutableMap.Builder<BlockState, VoxelShape> builder = ImmutableMap.builder();
        for(BlockState state : this.stateDefinition.getPossibleStates()) {
            VoxelShape shape = cache.getFirst().get(state.getValues());
            if(shape == null)
                return; // fallback to vanilla logic
            builder.put(state, shape);
        }
        cir.setReturnValue(builder.build());
    }

    @Inject(method = "makeShapes", at = @At("RETURN"))
    private synchronized void storeCachedShapesByProperty(float f1, float f2, float f3, float f4, float f5, float f6, CallbackInfoReturnable<Map<BlockState, VoxelShape>> cir) {
        // never populate cache as a non-vanilla block
        if((Class<?>)this.getClass() != WallBlock.class)
            return;
        ImmutableList<Float> key = ImmutableList.of(f1, f2, f3, f4, f5, f6);
        if(!CACHE_BY_SHAPE_VALS.containsKey(key)) {
            Map<Map<Property<?>, Comparable<?>>, VoxelShape> cacheByProperties = new HashMap<>();
            Map<BlockState, VoxelShape> shapeMap = cir.getReturnValue();
            for(Map.Entry<BlockState, VoxelShape> entry : shapeMap.entrySet()) {
                cacheByProperties.put(entry.getKey().getValues(), entry.getValue());
            }
            CACHE_BY_SHAPE_VALS.put(key, Pair.of(cacheByProperties, this.stateDefinition));
        }
    }
}
*///?} elif >=26.1 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author embeddedt
 * @reason Avoid excessive memory usage in modpacks that add many variations of wall blocks. The strategy here requires
 * multiple memoization maps, but is also the simplest way to do it without having to literally replicate the vanilla
 * logic (as that uses blockstates rather than property maps).
 */
@Mixin(WallBlock.class)
public class WallBlockMixin {
    @Unique
    private static final ConcurrentHashMap<Vector3d, VoxelShape> COLUMN_CACHE = new ConcurrentHashMap<>();
    @Unique
    private static final ConcurrentHashMap<List<Double>, VoxelShape> BOX_Z_CACHE = new ConcurrentHashMap<>();
    @Unique
    private static final ConcurrentHashMap<VoxelShape, Map<Direction, VoxelShape>> ROTATE_HORZ_CACHE = new ConcurrentHashMap<>();
    @Unique
    private static final ConcurrentHashMap<Pair<VoxelShape, VoxelShape>, VoxelShape> OR_CACHE = new ConcurrentHashMap<>();

    @WrapOperation(method = "makeShapes", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;column(DDD)Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    private VoxelShape memoizeColumn(double sizeXZ, double minY, double postHeight, Operation<VoxelShape> original) {
        return COLUMN_CACHE.computeIfAbsent(new Vector3d(sizeXZ, minY, postHeight), l -> original.call(sizeXZ, minY, postHeight));
    }

    @WrapOperation(method = "makeShapes", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;boxZ(DDDDD)Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    private VoxelShape memoizeBoxZ(double sizeX, double minY, double maxY, double minZ, double maxZ, Operation<VoxelShape> original) {
        return BOX_Z_CACHE.computeIfAbsent(List.of(sizeX, minY, maxY, minZ, maxZ), l -> original.call(sizeX, minY, maxY, minZ, maxZ));
    }

    @WrapOperation(method = "makeShapes", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/shapes/Shapes;rotateHorizontal(Lnet/minecraft/world/phys/shapes/VoxelShape;)Ljava/util/Map;"))
    private Map<Direction, VoxelShape> memoizeRotateHorizontal(VoxelShape north, Operation<Map<Direction, VoxelShape>> original) {
        return ROTATE_HORZ_CACHE.computeIfAbsent(north, l -> original.call(north));
    }

    @WrapOperation(method = "lambda$makeShapes$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/shapes/Shapes;or(Lnet/minecraft/world/phys/shapes/VoxelShape;Lnet/minecraft/world/phys/shapes/VoxelShape;)Lnet/minecraft/world/phys/shapes/VoxelShape;"))
    private static VoxelShape memoizeOr(VoxelShape one, VoxelShape two, Operation<VoxelShape> original) {
        return OR_CACHE.computeIfAbsent(Pair.of(one, two), l -> original.call(one, two));
    }
}
//?}
