package org.embeddedt.modernfix.common.mixin.perf.release_protochunks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.ImposterProtoChunk;
import org.embeddedt.modernfix.ModernFix;
//? if <26.4 {
import org.spongepowered.asm.mixin.Final;
//?}
import org.spongepowered.asm.mixin.Mixin;
//? if <26.4 {
import org.spongepowered.asm.mixin.Shadow;
//?}
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ImposterProtoChunk.class)
public class ImposterProtoChunkMixin {
    //? if <26.4 {
    @Shadow
    @Final
    private boolean allowWrites;
    //?}

    /**
     * @author embeddedt
     * @reason Hide live BlockEntity instances from worldgen through ImposterProtoChunk wrappers.
     */
    @ModifyExpressionValue(method = "getBlockEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/LevelChunk;getBlockEntity(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;"))
    private BlockEntity avoidLeakingLiveBE(BlockEntity original, @Local(ordinal = 0, argsOnly = true) BlockPos pos) {
        //? if <26.4 {
        if (!this.allowWrites && original != null && original.getLevel() != null) {
        //?} elif >=26.4 {
        /*if (original != null && original.getLevel() != null) {
        *///?}
            ModernFix.LOGGER.debug("Blocked accessing the main level BlockEntity at {} from the ImposterProtoChunk wrapper, as this is unsafe during worldgen.", pos, new Exception("Stacktrace"));
            return null;
        } else {
            return original;
        }
    }
}
