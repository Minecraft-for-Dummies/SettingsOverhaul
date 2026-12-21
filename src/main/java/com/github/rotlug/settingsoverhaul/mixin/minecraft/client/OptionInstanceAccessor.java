package com.github.rotlug.settingsoverhaul.mixin.minecraft.client;

import net.minecraft.client.OptionInstance;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OptionInstance.class)
public interface OptionInstanceAccessor<T> {

    @Accessor("caption")
    Component settingsoverhaul$caption();

    @Accessor("tooltip")
    OptionInstance.TooltipSupplier<T> settingsoverhaul$tooltip();

    @Accessor("initialValue")
    T settingsoverhaul$initialValue();
}
