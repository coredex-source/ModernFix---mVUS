//? if <26.3 {
package org.embeddedt.modernfix.common.mixin.feature.integrated_server_lockstep;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.Entity;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.duck.ITickSyncedServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPacketListener.class)
@ClientOnlyMixin
public class ClientPacketListenerMixin {

    @Unique
    private int mfix$getLerpSteps(Entity entity, int steps) {
        return ((ClientPacketListener) (Object) this).getConnection().isMemoryConnection() && ITickSyncedServer.shouldTrackEveryTick(entity.getType()) ? 1 : steps;
    }

    //? if <26.1 {
    /*@WrapOperation(method = { "handleTeleportEntity", "handleMoveEntity" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;lerpTo(DDDFFI)V"))
    private void mfix$lerpInOneStep(Entity entity, double x, double y, double z, float yRot, float xRot, int steps, Operation<Void> original) {
        original.call(entity, x, y, z, yRot, xRot, this.mfix$getLerpSteps(entity, steps));
    }
    *///?}

    @WrapOperation(method = "handleRotateMob", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;lerpHeadTo(FI)V"))
    private void mfix$lerpHeadInOneStep(Entity entity, float yHeadRot, int steps, Operation<Void> original) {
        original.call(entity, yHeadRot, this.mfix$getLerpSteps(entity, steps));
    }
}
//?}
