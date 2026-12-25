package org.embeddedt.modernfix.common.mixin.perf.background_system_info;

import net.minecraft.SystemReport;
import org.embeddedt.modernfix.util.SharedSystemInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
//? if <26.4 {
import oshi.SystemInfo;
//?} elif >=26.4 {
/*import oshi.spi.SystemInfoProvider;
*///?}

@Mixin(SystemReport.class)
public class SystemReportMixin {
    //? if <26.4 {
    @Redirect(method = "*", at = @At(value = "NEW", target = "oshi/SystemInfo", remap = false), require = 1)
    private SystemInfo useSharedSystemInfo() {
    //?} elif >=26.4 {
    /*@Redirect(method = "*", at = @At(value = "INVOKE", target = "Loshi/spi/SystemInfoFactory;create()Loshi/spi/SystemInfoProvider;", remap = false), require = 1)
    private SystemInfoProvider useSharedSystemInfo() {
    *///?}
        return SharedSystemInfo.get();
    }
}
