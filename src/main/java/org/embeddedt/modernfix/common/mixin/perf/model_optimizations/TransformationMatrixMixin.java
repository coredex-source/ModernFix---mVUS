package org.embeddedt.modernfix.common.mixin.perf.model_optimizations;

import com.mojang.math.Transformation;
//? if <26.1 {
/*import org.joml.Matrix4f;
*///?}
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
//? if >=26.1 {
import org.joml.Matrix4fc;
//?}
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Objects;

@Mixin(Transformation.class)
@ClientOnlyMixin
public class TransformationMatrixMixin {
    //? if <26.1 {
    /*@Shadow @Final private Matrix4f matrix;
    *///?} elif >=26.1 {
    @Shadow @Final private Matrix4fc matrix;
    //?}
    private Integer cachedHashCode = null;
    /**
     * @author embeddedt
     * @reason use cached hashcode if exists
     */
    @Overwrite(remap = false)
    public int hashCode() {
        int hash;
        if(cachedHashCode != null) {
            hash = cachedHashCode;
        } else {
            hash = Objects.hashCode(this.matrix);
            cachedHashCode = hash;
        }
        return hash;
    }
}
