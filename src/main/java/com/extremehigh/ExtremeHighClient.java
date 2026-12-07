package com.extremehigh;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.ParticlesMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ExtremeHigh: when FPS drops, it lowers heavy settings step by step
 * (render distance -> entity distance -> particles). When FPS recovers it
 * restores them in reverse order, never going above what the player chose.
 */
public class ExtremeHighClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("ExtremeHigh");
    private static final double LOW_ENTITY = 0.5;

    private ExtremeHighConfig config;
    private int tickCounter, lowCount, highCount;
    private long lastGc;

    private int userDistance = -1, lastSetDistance = -1;
    private double userEntity = 1.0;
    private boolean entityLowered;
    private ParticlesMode userParticles = ParticlesMode.ALL;
    private boolean particlesLowered;

    @Override
    public void onInitializeClient() {
        config = ExtremeHighConfig.load();
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
        LOGGER.info("ExtremeHigh loaded");
    }

    private void onTick(MinecraftClient client) {
        if (client.world == null || client.options == null) {
            lowCount = 0;
            highCount = 0;
            return;
        }
        if (++tickCounter < 20) return; // once per second
        tickCounter = 0;

        try {
            adapt(client);
            if (config.memoryGuard) guardMemory();
        } catch (Throwable t) {
            // ExtremeHigh must never crash the game
            LOGGER.warn("ExtremeHigh error (ignored)", t);
        }
    }

    private void adapt(MinecraftClient client) {
        GameOptions o = client.options;
        syncUserValues(o);

        int fps = client.getCurrentFps();
        if (fps < config.lowFps) {
            lowCount++;
            highCount = 0;
        } else if (fps > config.highFps) {
            highCount++;
            lowCount = 0;
        } else {
            lowCount = 0;
            highCount = 0;
        }

        if (lowCount >= config.lowSeconds) {
            degrade(o);
            lowCount = 0;
        } else if (highCount >= config.highSeconds) {
            recover(o);
            highCount = 0;
        }
    }

    /** Detects when the player changes a setting by hand and respects it. */
    private void syncUserValues(GameOptions o) {
        int dist = o.getViewDistance().getValue();
        if (userDistance < 0 || dist != lastSetDistance) {
            userDistance = dist;
            lastSetDistance = dist;
        }
        if (entityLowered && Math.abs(o.getEntityDistanceScaling().getValue() - LOW_ENTITY) > 0.001) {
            entityLowered = false;
        }
        if (particlesLowered && o.getParticles().getValue() != ParticlesMode.MINIMAL) {
            particlesLowered = false;
        }
    }

    private void degrade(GameOptions o) {
        int dist = o.getViewDistance().getValue();
        if (config.adaptRenderDistance && dist > config.minRenderDistance) {
            o.getViewDistance().setValue(dist - 1);
            lastSetDistance = dist - 1;
            return;
        }
        if (config.adaptEntityDistance && !entityLowered
                && o.getEntityDistanceScaling().getValue() > LOW_ENTITY + 0.001) {
            userEntity = o.getEntityDistanceScaling().getValue();
            o.getEntityDistanceScaling().setValue(LOW_ENTITY);
            entityLowered = true;
            return;
        }
        if (config.adaptParticles && !particlesLowered
                && o.getParticles().getValue() != ParticlesMode.MINIMAL) {
            userParticles = o.getParticles().getValue();
            o.getParticles().setValue(ParticlesMode.MINIMAL);
            particlesLowered = true;
        }
    }

    private void recover(GameOptions o) {
        if (particlesLowered) {
            o.getParticles().setValue(userParticles);
            particlesLowered = false;
            return;
        }
        if (entityLowered) {
            o.getEntityDistanceScaling().setValue(userEntity);
            entityLowered = false;
            return;
        }
        int dist = o.getViewDistance().getValue();
        if (dist < userDistance) {
            o.getViewDistance().setValue(dist + 1);
            lastSetDistance = dist + 1;
        }
    }

    private void guardMemory() {
        Runtime rt = Runtime.getRuntime();
        long used = rt.totalMemory() - rt.freeMemory();
        long now = System.currentTimeMillis();
        if (used > rt.maxMemory() * config.ramLimit
                && now - lastGc > config.gcCooldownSeconds * 1000L) {
            lastGc = now;
            System.gc();
        }
    }
}
