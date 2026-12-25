package org.embeddedt.modernfix.common.mixin.perf.dynamic_dfu;

//? if >=26.1 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
//?}
import com.mojang.datafixers.DataFixerBuilder;
import net.minecraft.util.datafix.DataFixers;
import org.embeddedt.modernfix.dfu.DFUBlaster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
//? if <26.1 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
*///?}

@Mixin(DataFixers.class)
public class DataFixersMixin {
    //? if <26.1 {
    /*@ModifyReturnValue(method = "createFixerUpper", at = @At("RETURN"))
    *///?} elif >=26.1 {
    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "INVOKE", target = "Lcom/mojang/datafixers/DataFixerBuilder;build()Lcom/mojang/datafixers/DataFixerBuilder$Result;"))
    //?}
    private static DataFixerBuilder.Result setupMapBlasting(DataFixerBuilder.Result original) {
        DFUBlaster.blastMaps();
        return original;
    }
}
