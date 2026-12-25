package org.embeddedt.modernfix.util;

//? if <26.4 {
import oshi.SystemInfo;
//?} elif >=26.4 {
/*import oshi.spi.SystemInfoFactory;
import oshi.spi.SystemInfoProvider;
*///?}

/**
 * OSHI caches hardware facts per instance, and some (the CPU identity on Linux runs lshw) take over a second.
 */
public final class SharedSystemInfo {
    private SharedSystemInfo() {
    }

    private static final class Holder {
        //? if <26.4 {
        static final SystemInfo INSTANCE = new SystemInfo();
        //?} elif >=26.4 {
        /*static final SystemInfoProvider INSTANCE = SystemInfoFactory.create();
        *///?}
    }

    //? if <26.4 {
    public static SystemInfo get() {
    //?} elif >=26.4 {
    /*public static SystemInfoProvider get() {
    *///?}
        return Holder.INSTANCE;
    }
}
