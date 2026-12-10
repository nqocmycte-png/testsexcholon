package com.example.survivalclient.oresim;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.OptionalLong;

/** Stores seeds locally, keyed by normalized multiplayer server address. */
public final class ServerSeedStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("oresim_server_seeds.json");
    private static JsonObject seeds = new JsonObject();

    private ServerSeedStore() {}

    public static synchronized void load() {
        if (!Files.exists(PATH)) {
            seeds = new JsonObject();
            return;
        }
        try {
            JsonObject loaded = GSON.fromJson(Files.readString(PATH), JsonObject.class);
            seeds = loaded == null ? new JsonObject() : loaded;
        } catch (IOException | RuntimeException exception) {
            seeds = new JsonObject();
            System.err.println("[OreSim] Could not read server seed store: " + exception.getMessage());
        }
    }

    public static synchronized OptionalLong get(String serverAddress) {
        String key = normalize(serverAddress);
        if (key == null || !seeds.has(key) || !seeds.get(key).isJsonPrimitive()) return OptionalLong.empty();
        try {
            return OptionalLong.of(seeds.get(key).getAsLong());
        } catch (RuntimeException ignored) {
            return OptionalLong.empty();
        }
    }

    public static synchronized boolean put(String serverAddress, long seed) {
        String key = normalize(serverAddress);
        if (key == null) return false;
        seeds.addProperty(key, Long.toString(seed));
        return save();
    }

    public static synchronized boolean remove(String serverAddress) {
        String key = normalize(serverAddress);
        if (key == null) return false;
        seeds.remove(key);
        return save();
    }

    public static String currentServerAddress(net.minecraft.client.MinecraftClient client) {
        if (client == null || client.getCurrentServerEntry() == null) return null;
        return client.getCurrentServerEntry().address;
    }

    public static String displayAddress(String address) {
        return address == null || address.isBlank() ? "Chưa kết nối server" : address;
    }

    private static String normalize(String address) {
        if (address == null || address.isBlank()) return null;
        return address.trim().toLowerCase(Locale.ROOT);
    }

    private static boolean save() {
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(seeds));
            return true;
        } catch (IOException exception) {
            System.err.println("[OreSim] Could not save server seed store: " + exception.getMessage());
            return false;
        }
    }
}
