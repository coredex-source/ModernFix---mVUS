//? if <26.1 {
/*package org.embeddedt.modernfix.dynamicresources;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.Identifier;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/^*
 * Handles loading models dynamically, rather than at startup time.
 ^/
public class DynamicModelProvider {
    private final Map<Identifier, UnbakedModel> internalModels;
    private final Cache<Identifier, Optional<UnbakedModel>> loadedModels =
            CacheBuilder.newBuilder()
                    .expireAfterAccess(3, TimeUnit.MINUTES)
                    .maximumSize(1000)
                    .concurrencyLevel(8)
                    .softValues()
                    .build();

    public DynamicModelProvider(Map<Identifier, UnbakedModel> initialModels) {
        this.internalModels = initialModels;
    }

    public UnbakedModel getModel(Identifier location) {
        try {
            return loadedModels.get(location, () -> Optional.ofNullable(loadModel(location))).orElse(null);
        } catch(ExecutionException e) {
            throw new RuntimeException(e.getCause());
        }
    }

    private UnbakedModel loadModel(Identifier location) {
        return null; /^ TODO :) ^/
    }
}
*///?}
