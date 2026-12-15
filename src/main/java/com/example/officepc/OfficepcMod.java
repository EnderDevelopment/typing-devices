package com.example.officepc;

import net.fabricmc.api.ModInitializer;

public class OfficepcMod implements ModInitializer {
    public static final String MOD_ID = "officepc";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
