package com.github.rotlug.settingsoverhaul.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class SettingsOverhaulConfig {
    public static final ModConfigSpec SPEC;
    public static final Client CLIENT;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        CLIENT = new Client(builder);
        SPEC = builder.build();
    }

    private SettingsOverhaulConfig() {
    }

    /**
     * Reads a config value, falling back to {@code fallback} while the config has not been loaded yet.
     */
    public static <T> T clientOr(ModConfigSpec.ConfigValue<T> value, T fallback) {
        try {
            return value.get();
        } catch (IllegalStateException e) {
            return fallback;
        }
    }

    public static final class Client {
        public final ModConfigSpec.BooleanValue customOptionsScreen;
        public final ModConfigSpec.BooleanValue firstLaunchScreen;

        private Client(ModConfigSpec.Builder builder) {
            customOptionsScreen = builder
                    .comment("Replace the vanilla Options screen with the overhauled settings screen.")
                    .define("customOptionsScreen", true);
            firstLaunchScreen = builder
                    .comment("Show a graphics preset picker the first time the title screen opens.")
                    .define("firstLaunchScreen", true);
        }
    }
}
