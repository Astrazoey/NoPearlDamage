package com.astrazoey.nopearldamage;

import com.astrazoey.nopearldamage.platform.Services;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Unified JSON config for all loaders, with versioning.
 * If the loaded config version is older than {@link #CURRENT_VERSION},
 * the config is regenerated with defaults.
 */
public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final int CURRENT_VERSION = 1;

    private static Path getConfigPath() {
        return Services.PLATFORM.getConfigDirectory().resolve("nopearldamage.json");
    }

    @SerializedName("config_version")
    public int configVersion = CURRENT_VERSION;

    @SerializedName("cracked_pearl_cooldown")
    public int crackedPearlCooldown = 1;

    @SerializedName("cracked_pearl_damage")
    public float crackedPearlDamage = 5.0F;

    @SerializedName("cracked_pearl_stack_size")
    public int crackedPearlStackSize = 64;

    @SerializedName("cracked_pearl_endermite_chance")
    public float crackedPearlEndermiteChance = 0.2F;

    @SerializedName("ender_pearl_endermite_chance")
    public float enderPearlEndermiteChance = 0.0F;

    public static Config load() {
        Path configPath = getConfigPath();
        if (Files.exists(configPath)) {
            try {
                String json = Files.readString(configPath);
                Config config = GSON.fromJson(json, Config.class);
                if (config == null || config.configVersion < CURRENT_VERSION) {
                    Constants.LOG.info("Config version is outdated, regenerating with defaults");
                    return createDefault();
                }
                return config;
            } catch (IOException e) {
                Constants.LOG.error("Failed to load config, using defaults", e);
                return createDefault();
            }
        } else {
            return createDefault();
        }
    }

    private static Config createDefault() {
        Config config = new Config();
        config.save();
        return config;
    }

    public void save() {
        Path configPath = getConfigPath();
        try {
            Files.createDirectories(configPath.getParent());
            Files.writeString(configPath, GSON.toJson(this));
            Constants.LOG.info("Config saved to {}", configPath);
        } catch (IOException e) {
            Constants.LOG.error("Failed to save config", e);
        }
    }
}
