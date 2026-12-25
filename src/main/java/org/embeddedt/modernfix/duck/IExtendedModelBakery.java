//? if <26.1 {
/*package org.embeddedt.modernfix.duck;

import net.minecraft.client.resources.model.ModelIdentifier;
import net.minecraft.client.resources.model.UnbakedModel;
import java.util.concurrent.locks.ReentrantLock;

public interface IExtendedModelBakery {
    void mfix$tick();
    void mfix$finishLoading();
    UnbakedModel mfix$loadUnbakedModelDynamic(ModelIdentifier location);
    UnbakedModel mfix$getMissingModel();
    ReentrantLock mfix$getLock();
}
*///?}
