package org.embeddedt.modernfix.common.mixin.perf.dynamic_entity_renderers;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.entity.EntityRendererMap;
//? if <26.4 {
import org.spongepowered.asm.mixin.Final;
//?}
import org.spongepowered.asm.mixin.Mixin;
//? if <26.4 {
import org.spongepowered.asm.mixin.Shadow;
//?}
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=26.4 {
/*import java.util.Map;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.HashMap;
*///?}

//? if <26.4 {
import java.util.Map;
//?}

@Mixin(EntityRenderers.class)
@ClientOnlyMixin
public class EntityRenderersMixin {
    //? if <26.4 {
    @Shadow @Final private static Map<EntityType<?>, EntityRendererProvider<?>> PROVIDERS;
    //?}

    @Inject(method = "createEntityRenderers", at = @At("HEAD"), cancellable = true)
    //? if <26.1 {
    /*private static void createDynamicRendererLoader(EntityRendererProvider.Context context, CallbackInfoReturnable<Map<EntityType<?>, EntityRenderer<?>>> cir) {
        cir.setReturnValue(new EntityRendererMap(PROVIDERS, context));
    *///?} elif >=26.1 <26.4 {
    private static void createDynamicRendererLoader(EntityRendererProvider.Context context, CallbackInfoReturnable<Map<EntityType<?>, EntityRenderer<?, ?>>> cir) {
        cir.setReturnValue(new EntityRendererMap(PROVIDERS, context));
    //?} elif >=26.4 {
    /*private static void createDynamicRendererLoader(EntityRendererProvider.Context context, CallbackInfoReturnable<Map<EntityType<?>, EntityRenderer<?, ?>>> cir) {
        Map<EntityType<?>, EntityRendererProvider<?>> providers = new HashMap<>();
        for (Holder.Reference<EntityType<?>> holder : BuiltInRegistries.ENTITY_TYPE.holders()) {
            EntityRendererProvider<?> provider = BuiltInClientRegistries.ENTITY_RENDERER.getValue(holder.key().identifier());
            if (provider != null) {
                providers.put(holder.value(), provider);
            }
        }
        cir.setReturnValue(new EntityRendererMap(providers, context));
    *///?}
        ModernFix.LOGGER.info("Dynamic entity renderer hook setup");
    }
}
