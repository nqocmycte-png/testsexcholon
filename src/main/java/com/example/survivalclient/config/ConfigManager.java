package com.example.survivalclient.config;

/**
 * Simple singleton-style settings holder for the OreSim / SeedRay bridge.
 * The original survival-client had a richer config system; this provides
 * just enough for SeedRayBridge and XrayConfigScreenBase to compile and run.
 */
public final class ConfigManager {
    private static final ModSettings INSTANCE = new ModSettings();

    private ConfigManager() {
    }

    /** Returns the shared settings instance. */
    public static ModSettings get() {
        return INSTANCE;
    }

    /** Convenience so callers can mutate and later persist if needed. */
    public static void setOreSimEnabled(boolean enabled) {
        INSTANCE.oreSimEnabled = enabled;
    }

    public static void setOreSimChunkRadius(int radius) {
        INSTANCE.oreSimChunkRadius = Math.max(1, Math.min(32, radius));
    }

    public static void setOreDiamond(boolean enabled) {
        INSTANCE.oreDiamond = enabled;
    }

    public static void setOreAncientDebris(boolean enabled) {
        INSTANCE.oreAncientDebris = enabled;
    }
}
