package com.extremehigh;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Settings file: .minecraft/config/extremehigh.json (created automatically). */
public class ExtremeHighConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public boolean adaptRenderDistance = true;
    public boolean adaptEntityDistance = true;
    public boolean adaptParticles = true;
    public boolean memoryGuard = true;

    public int minRenderDistance = 5;
    public int lowFps = 25;
    public int highFps = 70;
    public int lowSeconds = 5;
    public int highSeconds = 15;
    public double ramLimit = 0.85;
    public int gcCooldownSeconds = 60;

    public static ExtremeHighConfig load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("extremehigh.json");
        ExtremeHighConfig config = new ExtremeHighConfig();
        try {
            if (Files.exists(path)) {
                ExtremeHighConfig read = GSON.fromJson(Files.readString(path), ExtremeHighConfig.class);
                if (read != null) config = read;
            }
            config.sanitize();
            Files.writeString(path, GSON.toJson(config));
        } catch (Exception e) {
            ExtremeHighClient.LOGGER.warn("Could not read config, using defaults", e);
            config = new ExtremeHighConfig();
        }
        return config;
    }

    private void sanitize() {
        minRenderDistance = Math.max(2, Math.min(32, minRenderDistance));
        lowFps = Math.max(5, Math.min(240, lowFps));
        highFps = Math.max(lowFps + 10, Math.min(500, highFps));
        lowSeconds = Math.max(1, Math.min(60, lowSeconds));
        highSeconds = Math.max(3, Math.min(300, highSeconds));
        ramLimit = Math.max(0.5, Math.min(0.97, ramLimit));
        gcCooldownSeconds = Math.max(10, Math.min(3600, gcCooldownSeconds));
    }
}
