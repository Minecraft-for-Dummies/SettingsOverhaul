package com.github.rotlug.settingsoverhaul.client.options;

@FunctionalInterface
public interface SnapSink {

    void accept(int x, int y, int range);
}
