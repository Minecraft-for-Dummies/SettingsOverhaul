package com.github.rotlug.settingsoverhaul;

import com.github.rotlug.settingsoverhaul.config.SettingsOverhaulConfig;
import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(value = SettingsOverhaul.MOD_ID, dist = Dist.CLIENT)
public class SettingsOverhaul {
    public static final String MOD_ID = "settingsoverhaul";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SettingsOverhaul(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, SettingsOverhaulConfig.SPEC);
    }
}
