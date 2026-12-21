package com.github.rotlug.settingsoverhaul.compat.nomansland;

import com.github.rotlug.settingsoverhaul.client.options.entry.Entry;
import com.github.rotlug.settingsoverhaul.client.options.entry.SettingEntry;
import com.github.rotlug.settingsoverhaul.client.options.setting.CycleSetting;
import com.farcr.nomansland.NMLConfig;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class NoMansLandSettings {

    public static Entry invertedBellBlur() {
        return toggle("inverted_bell_blur", NMLConfig.INVERTED_BELL_BLUR);
    }

    private static Entry toggle(String key, ModConfigSpec.BooleanValue value) {
        return new SettingEntry(CycleSetting.toggle(Component.translatable("settingsoverhaul.options." + key), value::get, enabled -> {
            value.set(enabled);
            value.save();
        }).defaultValue(value.getDefault()).tooltip(Component.translatable("settingsoverhaul.options." + key + ".tooltip")));
    }
}
