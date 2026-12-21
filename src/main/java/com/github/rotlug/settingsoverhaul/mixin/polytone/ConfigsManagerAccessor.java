package com.github.rotlug.settingsoverhaul.mixin.polytone;

import net.mehvahdjukaar.polytone.content.config.ConfigsManager;
import net.mehvahdjukaar.polytone.content.config.OptionHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Collection;
import java.util.List;

@Mixin(value = ConfigsManager.class, remap = false)
public interface ConfigsManagerAccessor {

    @Invoker("shownOptions")
    List<OptionHolder<?>> settingsoverhaul$shownOptions();

    @Invoker("saveConfigsToDisk")
    void settingsoverhaul$saveConfigsToDisk(Collection<OptionHolder<?>> edited);
}
