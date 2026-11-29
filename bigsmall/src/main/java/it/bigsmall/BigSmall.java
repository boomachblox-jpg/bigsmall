package it.bigsmall;

import net.fabricmc.api.ModInitializer;

public class BigSmall implements ModInitializer {
    public static final String MOD_ID = "bigsmall";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
