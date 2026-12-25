package org.embeddedt.modernfix.common.mixin.perf.attribute_supplier_dedup;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import org.embeddedt.modernfix.ModernFixFabric;
import org.embeddedt.modernfix.entity.AttributeInstanceTemplates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.Map;

@Mixin(AttributeSupplier.Builder.class)
public class AttributeSupplierBuilderMixin {
    /**
     * @author embeddedt
     * @reason canonicalize identical AttributeInstance templates, many entities are created with the same values
     */
    @ModifyArg(method = "build", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeSupplier;<init>(Ljava/util/Map;)V"))
    private Map<Holder<Attribute>, AttributeInstance> deduplicateInstances(Map<Holder<Attribute>, AttributeInstance> instances) {
        // The interning has overhead, so we only apply it early during the launch, when mods are normally
        // registering the custom attribute suppliers.
        if (ModernFixFabric.registryEventsFired) {
            return instances;
        }
        Map<Holder<Attribute>, AttributeInstance> interned = new Object2ObjectOpenHashMap<>(instances.size());
        instances.forEach((a, i) -> interned.put(a, AttributeInstanceTemplates.intern(i)));
        return interned;
    }
}
