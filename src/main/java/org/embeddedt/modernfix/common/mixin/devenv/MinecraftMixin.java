package org.embeddedt.modernfix.common.mixin.devenv;

import com.mojang.authlib.minecraft.UserApiService;
//? if <26.3 {
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
//?}
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
//? if >=26.3 {
/*import com.mojang.authlib.services.MinecraftServicesDiscoveryService;
*///?}

@Mixin(Minecraft.class)
@ClientOnlyMixin
public class MinecraftMixin {
    /**
     * @author embeddedt
     * @reason avoid exception stacktrace being printed in dev
     */
    @Overwrite
    //? if <26.2 {
    private UserApiService createUserApiService(YggdrasilAuthenticationService yggdrasilAuthenticationService, GameConfig arg) {
    //?} elif >=26.2 <26.3 {
    /*private static UserApiService createUserApiService(YggdrasilAuthenticationService yggdrasilAuthenticationService, GameConfig arg) {
    *///?} elif >=26.3 {
    /*private static UserApiService createUserApiService(MinecraftServicesDiscoveryService servicesDiscoveryService, GameConfig arg) {
    *///?}
        return UserApiService.OFFLINE;
    }
}
