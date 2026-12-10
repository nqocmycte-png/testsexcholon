package com.example.survivalclient.config;

/**
 * Minimal settings bridge used by SeedRayBridge and the G-key seed UI.
 * This is a lightweight stand-in so the PHLYNH client can compile without
 * the full original survival-client settings system.
 */
public final class ModSettings {
    /** Master switch for ore simulation / prediction. */
    public boolean oreSimEnabled = true;

    /** Chunk radius used for prediction (clamped 1–32 by SeedRayBridge). */
    public int oreSimChunkRadius = 8;

    /** Whether diamond ore predictions are shown. */
    public boolean oreDiamond = true;

    /** Whether ancient debris predictions are shown. */
    public boolean oreAncientDebris = true;

    public ModSettings() {
    }

    public ModSettings copy() {
        ModSettings copy = new ModSettings();
        copy.oreSimEnabled = this.oreSimEnabled;
        copy.oreSimChunkRadius = this.oreSimChunkRadius;
        copy.oreDiamond = this.oreDiamond;
        copy.oreAncientDebris = this.oreAncientDebris;
        return copy;
    }
}
