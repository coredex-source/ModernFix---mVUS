//? if <26.1 {
/*package org.embeddedt.modernfix.dynamicresources;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.ModelIdentifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockState;

import java.util.concurrent.ExecutionException;

public class ModelLocationCache {
    private static final LoadingCache<BlockState, ModelIdentifier> blockLocationCache = CacheBuilder.newBuilder()
            .maximumSize(10000)
            .build(new CacheLoader<BlockState, ModelIdentifier>() {
                @Override
                public ModelIdentifier load(BlockState key) throws Exception {
                    return BlockModelShaper.stateToModelLocation(key);
                }
            });

    private static final LoadingCache<Item, ModelIdentifier> itemLocationCache = CacheBuilder.newBuilder()
            .maximumSize(10000)
            .build(new CacheLoader<Item, ModelIdentifier>() {
                @Override
                public ModelIdentifier load(Item key) throws Exception {
                    return new ModelIdentifier(BuiltInRegistries.ITEM.getKey(key), "inventory");
                }
            });

    public static ModelIdentifier get(BlockState state) {
        if(state == null)
            return null;
        try {
            return blockLocationCache.get(state);
        } catch(ExecutionException e) {
            throw new RuntimeException(e.getCause());
        }
    }

    public static ModelIdentifier get(Item item) {
        if(item == null)
            return null;
        try {
            return itemLocationCache.get(item);
        } catch(ExecutionException e) {
            throw new RuntimeException(e.getCause());
        }
    }
}
*///?}
