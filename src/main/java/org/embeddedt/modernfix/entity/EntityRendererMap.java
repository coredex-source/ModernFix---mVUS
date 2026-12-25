package org.embeddedt.modernfix.entity;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
//? if <26.1 {
/*import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
*///?}
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import org.embeddedt.modernfix.ModernFix;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

//? if <26.1 {
/*import java.util.AbstractCollection;
import java.util.AbstractSet;
*///?}
import java.util.Collection;
//? if <26.1 {
/*import java.util.Iterator;
*///?}
import java.util.Map;
//? if <26.1 {
/*import java.util.Objects;
import java.util.Optional;
*///?}
import java.util.Set;
import java.util.concurrent.ExecutionException;

//? if <26.1 {
/*@SuppressWarnings("OptionalAssignedToNull")
public class EntityRendererMap implements Map<EntityType<?>, EntityRenderer<?>> {
*///?} elif >=26.1 {
public class EntityRendererMap implements Map<EntityType<?>, EntityRenderer<?, ?>> {
//?}
    private final Map<EntityType<?>, EntityRendererProvider<?>> rendererProviders;
    //? if <26.1 {
    /*private final LoadingCache<EntityType<?>, Optional<EntityRenderer<?>>> rendererMap;
    *///?} elif >=26.1 {
    private final LoadingCache<EntityType<?>, EntityRenderer<?, ?>> rendererMap;
    //?}
    private final EntityRendererProvider.Context context;

    public EntityRendererMap(Map<EntityType<?>, EntityRendererProvider<?>> rendererProviders, EntityRendererProvider.Context context) {
        this.rendererProviders = rendererProviders;
        this.context = context;
        this.rendererMap = CacheBuilder.newBuilder().build(new RenderConstructor());
    }

    //? if <26.1 {
    /*class RenderConstructor extends CacheLoader<EntityType<?>, Optional<EntityRenderer<?>>> {
    *///?} elif >=26.1 {
    class RenderConstructor extends CacheLoader<EntityType<?>, EntityRenderer<?, ?>> {
    //?}
        @Override
        //? if <26.1 {
        /*public Optional<EntityRenderer<?>> load(EntityType<?> key) throws Exception {
        *///?} elif >=26.1 {
        public EntityRenderer<?, ?> load(EntityType<?> key) throws Exception {
        //?}
            EntityRendererProvider<?> provider = rendererProviders.get(key);
            //? if <26.1 {
            /*if(provider == null)
                return Optional.empty();
            *///?}
            synchronized(EntityRenderers.class) {
                //? if <26.1 {
                /*EntityRenderer<?> renderer;
                *///?} elif >=26.1 {
                EntityRenderer<?, ?> renderer;
                //?}
                try {
                    //? if >=26.1 {
                    if(provider == null)
                        throw new RuntimeException("Provider not registered");
                    //?}
                    renderer = provider.create(context);
                    ModernFix.LOGGER.info("Loaded entity {}", BuiltInRegistries.ENTITY_TYPE.getKey(key));
                } catch(RuntimeException e) {
                    ModernFix.LOGGER.error("Failed to create entity model for " + BuiltInRegistries.ENTITY_TYPE.getKey(key) + ":", e);
                    renderer = new ErroredEntityRenderer<>(context);
                }
                //? if <26.1 {
                /*return Optional.ofNullable(renderer);
                *///?} elif >=26.1 {
                return renderer;
                //?}
            }
        }
    }

    @Override
    public int size() {
        return rendererProviders.size();
    }

    @Override
    public boolean isEmpty() {
        return rendererProviders.isEmpty();
    }

    @Override
    public boolean containsKey(Object o) {
        return rendererProviders.containsKey(o);
    }

    @Override
    public boolean containsValue(Object o) {
        return false;
    }

    @Override
    //? if <26.1 {
    /*public EntityRenderer<?> get(Object o) {
    *///?} elif >=26.1 {
    public EntityRenderer<?, ?> get(Object o) {
    //?}
        try {
            //? if <26.1 {
            /*Optional<EntityRenderer<?>> renderer = rendererMap.get((EntityType<?>)o);
            return renderer.orElse(null);
            *///?} elif >=26.1 {
            EntityRenderer<?, ?> renderer = rendererMap.get((EntityType<?>)o);
            if(renderer == null)
                throw new AssertionError("Returned entity renderer should never be null");
            return renderer;
            //?}
        } catch (IllegalStateException e) {
            return null; /* emulate value not being present if recursive load occurs */
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    @Nullable
    @Override
    //? if <26.1 {
    /*public EntityRenderer<?> put(EntityType<?> entityType, EntityRenderer<?> entityRenderer) {
        Optional<EntityRenderer<?>> old = rendererMap.getIfPresent(entityType);
        rendererMap.put(entityType, Optional.ofNullable(entityRenderer));
        return old != null ? old.orElse(null) : null;
    *///?} elif >=26.1 {
    public EntityRenderer<?, ?> put(EntityType<?> entityType, EntityRenderer<?, ?> entityRenderer) {
        EntityRenderer<?, ?> old = rendererMap.getIfPresent(entityType);
        rendererMap.put(entityType, entityRenderer);
        return old;
    //?}
    }

    @Override
    //? if <26.1 {
    /*public EntityRenderer<?> remove(Object o) {
        Optional<EntityRenderer<?>> old = rendererMap.getIfPresent(o);
    *///?} elif >=26.1 {
    public EntityRenderer<?, ?> remove(Object o) {
        EntityRenderer<?, ?> r = rendererMap.getIfPresent(o);
    //?}
        rendererMap.invalidate(o);
        //? if <26.1 {
        /*return old != null ? old.orElse(null) : null;
        *///?} elif >=26.1 {
        return r;
        //?}
    }

    @Override
    //? if <26.1 {
    /*public void putAll(@NotNull Map<? extends EntityType<?>, ? extends EntityRenderer<?>> map) {
        rendererMap.putAll(Maps.transformValues(map, Optional::ofNullable));
    *///?} elif >=26.1 {
    public void putAll(@NotNull Map<? extends EntityType<?>, ? extends EntityRenderer<?, ?>> map) {
        rendererMap.putAll(map);
    //?}
    }

    @Override
    public void clear() {
        rendererMap.invalidateAll();
    }

    @NotNull
    @Override
    public Set<EntityType<?>> keySet() {
        return rendererProviders.keySet();
    }

    @NotNull
    @Override
    //? if <26.1 {
    /*public Collection<EntityRenderer<?>> values() {
        return new AbstractCollection<>() {
            @Override
            public Iterator<EntityRenderer<?>> iterator() {
                return Iterators.transform(Iterators.unmodifiableIterator(rendererProviders.keySet().iterator()), EntityRendererMap.this::get);
            }

            @Override
            public int size() {
                return rendererProviders.size();
            }
        };
    }

    private class Entry implements Map.Entry<EntityType<?>, EntityRenderer<?>> {
        private final EntityType<?> key;

        private Entry(EntityType<?> key) {
            this.key = key;
        }

        @Override
        public EntityType<?> getKey() {
            return key;
        }

        @Override
        public EntityRenderer<?> getValue() {
            return get(key);
        }

        @Override
        public EntityRenderer<?> setValue(EntityRenderer<?> value) {
            return put(key, value);
        }
    *///?} elif >=26.1 {
    public Collection<EntityRenderer<?, ?>> values() {
        return rendererMap.asMap().values();
    //?}
    }

    @NotNull
    @Override
    //? if <26.1 {
    /*public Set<Map.Entry<EntityType<?>, EntityRenderer<?>>> entrySet() {
        return new AbstractSet<>() {
            @Override
            public Iterator<Map.Entry<EntityType<?>, EntityRenderer<?>>> iterator() {
                return Iterators.transform(Iterators.unmodifiableIterator(rendererProviders.keySet().iterator()), Entry::new);
            }

            @Override
            public boolean contains(Object o) {
                if (o instanceof Map.Entry<?,?> e) {
                    return rendererProviders.containsKey(e.getKey()) && Objects.equals(get(e.getKey()), e.getValue());
                } else {
                    return false;
                }
            }

            @Override
            public int size() {
                return rendererProviders.size();
            }
        };
    *///?} elif >=26.1 {
    public Set<Map.Entry<EntityType<?>, EntityRenderer<?, ?>>> entrySet() {
        return rendererMap.asMap().entrySet();
    //?}
    }
}
