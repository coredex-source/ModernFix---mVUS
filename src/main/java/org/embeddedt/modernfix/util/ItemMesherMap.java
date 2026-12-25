//? if <26.1 {
/*package org.embeddedt.modernfix.util;

import net.minecraft.client.resources.model.ModelIdentifier;
import net.minecraft.core.registries.BuiltInRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public class ItemMesherMap<K> implements Map<K, ModelIdentifier> {
    private final Function<K, ModelIdentifier> getLocation;

    public ItemMesherMap(Function<K, ModelIdentifier> getLocation) {
        this.getLocation = getLocation;
    }

    @Override
    public int size() {
        return BuiltInRegistries.ITEM.keySet().size();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean containsKey(Object key) {
        return true;
    }

    @Override
    public boolean containsValue(Object value) {
        return false;
    }

    @Override
    public ModelIdentifier get(Object key) {
        return getLocation.apply((K)key);
    }

    @Nullable
    @Override
    public ModelIdentifier put(K key, ModelIdentifier value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ModelIdentifier remove(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void putAll(@NotNull Map<? extends K, ? extends ModelIdentifier> m) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    @Override
    public Collection<ModelIdentifier> values() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    @Override
    public Set<Map.Entry<K, ModelIdentifier>> entrySet() {
        throw new UnsupportedOperationException();
    }
}
*///?}
