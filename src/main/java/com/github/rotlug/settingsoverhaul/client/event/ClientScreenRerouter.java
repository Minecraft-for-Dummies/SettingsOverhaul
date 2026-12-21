package com.github.rotlug.settingsoverhaul.client.event;

import com.github.rotlug.settingsoverhaul.SettingsOverhaul;
import com.github.rotlug.settingsoverhaul.client.options.FirstLaunchScreen;
import com.github.rotlug.settingsoverhaul.client.options.SettingsScreen;
import com.github.rotlug.settingsoverhaul.config.SettingsOverhaulConfig;
import com.github.rotlug.settingsoverhaul.mixin.minecraft.client.OptionsScreenAccessor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = SettingsOverhaul.MOD_ID, value = Dist.CLIENT)
public class ClientScreenRerouter {
    private static boolean firstLaunchChecked;

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        Screen screen = event.getScreen();
        if (screen == null) return;

        if (screen instanceof TitleScreen && !firstLaunchChecked) {
            firstLaunchChecked = true;
            if (SettingsOverhaulConfig.clientOr(SettingsOverhaulConfig.CLIENT.firstLaunchScreen, false) && FirstLaunchScreen.shouldShow()) {
                event.setNewScreen(new FirstLaunchScreen(screen));
                return;
            }
        }

        if (screen.getClass() == OptionsScreen.class && SettingsOverhaulConfig.clientOr(SettingsOverhaulConfig.CLIENT.customOptionsScreen, false)) {
            event.setNewScreen(new SettingsScreen(((OptionsScreenAccessor) screen).settingsoverhaul$lastScreen()));
        }
    }
}
