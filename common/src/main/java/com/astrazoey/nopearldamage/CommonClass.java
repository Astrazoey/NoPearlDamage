package com.astrazoey.nopearldamage;

import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;

/**
 * Common initialization logic shared across all loaders.
 */
public class CommonClass {

    private static Config config;

    /**
     * Runs the loader-agnostic initialization.
     * Each loader calls this from its own entrypoint.
     * The config must be loaded before items are registered,
     * since registration reads values from it.
     */
    public static void init() {
        Constants.LOG.info("Loading No Pearl Damage! configuration...");
        config = Config.load();
        NoPearlDamageItems.initialize();
    }

    public static Config getConfig() {
        return config;
    }
}
