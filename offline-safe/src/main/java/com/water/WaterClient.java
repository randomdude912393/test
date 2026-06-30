package com.water;

import net.fabricmc.api.ClientModInitializer;

public final class WaterClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("Water Client offline-safe build loaded.");
    }
}
