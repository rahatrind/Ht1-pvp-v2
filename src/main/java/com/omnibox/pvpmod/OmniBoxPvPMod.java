package com.omnibox.pvpmod;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OmniBoxPvPMod implements ClientModInitializer {
    public static final String MOD_ID = "omnibox-pvp-mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("OmniBox PvP & Optimizer initialized for Minecraft 1.21.11.");
    }
}
