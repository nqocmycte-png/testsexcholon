package com.example.survivalclient.oresim;

import com.example.survivalclient.config.ModSettings;
import com.example.survivalclient.oresim.ServerSeedStore;
import com.seedxray.client.XrayClientMod;
import com.seedxray.client.config.XrayConfig;
import com.seedxray.client.prediction.OreTarget;
import net.minecraft.client.MinecraftClient;
import java.util.OptionalLong;

/** Bridges the existing per-server seed GUI to the SeedRay vanilla predictor. */
public final class SeedRayBridge {
    private static String activeServerKey = "";
    private static boolean seedContextInitialized = false;
    private SeedRayBridge() {}

    public static void onServerChanged(MinecraftClient client, String address, ModSettings settings) {
        String key = address == null ? "" : address.trim().toLowerCase(java.util.Locale.ROOT);
        if (seedContextInitialized && key.equals(activeServerKey)) return;
        seedContextInitialized = true;
        activeServerKey = key;
        XrayConfig config = XrayClientMod.CONFIG.get();
        if (key.isEmpty()) {
            config.seedConfigured = false;
            config.enabled = false;
            config.worldSeed = 0L;
        } else {
            OptionalLong saved = ServerSeedStore.get(address);
            if (saved.isPresent()) {
                config.worldSeed = saved.getAsLong();
                config.seedConfigured = true;
                config.enabled = settings.oreSimEnabled;
                if (client.player != null) client.player.sendMessage(net.minecraft.text.Text.literal("§d[OreSim] §fĐã nạp seed riêng cho server này."), false);
            } else {
                config.worldSeed = 0L;
                config.seedConfigured = false;
                config.enabled = false;
                if (client.player != null) client.player.sendMessage(net.minecraft.text.Text.literal("§d[OreSim] §fServer này chưa có seed. Nhấn F8 để nhập seed."), false);
            }
        }
        syncOptions(settings);
        XrayClientMod.CONFIG.save();
        XrayClientMod.clearPredictionState();
    }

    public static void applySeed(long seed, ModSettings settings) {
        XrayConfig config = XrayClientMod.CONFIG.get();
        config.worldSeed = seed;
        config.seedConfigured = true;
        syncOptions(settings);
        XrayClientMod.CONFIG.save();
        XrayClientMod.clearPredictionState();
    }

    public static void clearSeed() {
        XrayConfig config = XrayClientMod.CONFIG.get();
        config.worldSeed = 0L;
        config.seedConfigured = false;
        config.enabled = false;
        XrayClientMod.CONFIG.save();
        XrayClientMod.clearPredictionState();
    }

    public static void syncOptions(ModSettings settings) {
        XrayConfig config = XrayClientMod.CONFIG.get();
        config.enabled = settings.oreSimEnabled && config.seedConfigured;
        config.predictionRadiusChunks = Math.max(1, Math.min(32, settings.oreSimChunkRadius));
        config.oreFilters.put(OreTarget.DIAMOND.name(), settings.oreDiamond);
        config.oreFilters.put(OreTarget.ANCIENT_DEBRIS.name(), settings.oreAncientDebris);
        config.applyDefaults();
    }
}
