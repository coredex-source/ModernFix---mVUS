package org.embeddedt.modernfix.duck;

//? if <26.1 {
/*import net.minecraft.client.resources.model.BakedModel;
*///?} elif >=26.1 {
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
//?}

public interface IModelHoldingBlockState {
    //? if <26.1 {
    /*BakedModel mfix$getModel();
    void mfix$setModel(BakedModel model);
    *///?} elif >=26.1 {
    BlockStateModel mfix$getModel();
    void mfix$setModel(BlockStateModel model);
    //?}
}
