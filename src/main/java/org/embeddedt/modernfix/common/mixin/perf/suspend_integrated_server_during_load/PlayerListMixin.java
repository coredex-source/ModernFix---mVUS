package org.embeddedt.modernfix.common.mixin.perf.suspend_integrated_server_during_load;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.Connection;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.duck.suspend_integrated_server_during_load.IDeferrableIntegratedServer;
import org.embeddedt.modernfix.packet.ClientLoadFinishedPayload;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
@ClientOnlyMixin
public class PlayerListMixin {
    @Shadow
    @Final
    private MinecraftServer server;

    @Inject(method = "placeNewPlayer", at = @At("RETURN"))
    private void sendConfigFinishedSentinelPacket(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
        if (connection.isMemoryConnection()) {
            if (ServerPlayNetworking.canSend(player, ClientLoadFinishedPayload.TYPE)) {
                ServerPlayNetworking.send(player, ClientLoadFinishedPayload.INSTANCE);
            } else if (this.server instanceof IDeferrableIntegratedServer deferrable) {
                deferrable.mfix$markClientLoadFinished();
            }
        }
    }
}
