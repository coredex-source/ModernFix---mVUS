package org.embeddedt.modernfix.api.entrypoint;
//? if <26.1 {
/*import net.minecraft.client.resources.model.*;
*///?}

/**
 * Implement this interface in a mod class and add it to "modernfix:integration_v1" in your mod metadata file
 * to integrate with ModernFix's features.
 */
public interface ModernFixClientIntegration {
    /**
     * Called when the dynamic resources status has changed during a model reload so mods know whether to run their
     * normal codepath or the dynamic version.
     *
     * @param enabled whether dynamic resources is enabled
     */
    default void onDynamicResourcesStatusChange(boolean enabled) {
    }
    //? if <26.1 {
    /*default BakedModel onBakedModelLoad(ModelIdentifier location, UnbakedModel baseModel, BakedModel originalModel, ModelState state, ModelBakery bakery, ModelBakery.TextureGetter textureGetter) {
        return originalModel;
    }
    *///?}
}
