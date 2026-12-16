package com.omnibox.pvpmod;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OmniBoxPvPMod implements ClientModInitializer {
    public static final String MOD_ID = "omnibox-pvp-mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean waterBucketHelperEnabled = true;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );
        KeyMapping toggleWaterBucketHelper = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "key.omnibox-pvp-mod.toggle_manual_water_bucket_helper",
                        InputConstants.Type.KEYSYM,
                        GLFW.GLFW_KEY_V,
                        category
                )
        );
        KeyMapping selectWaterBucket = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "key.omnibox-pvp-mod.select_water_bucket",
                        InputConstants.Type.KEYSYM,
                        GLFW.GLFW_KEY_B,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleWaterBucketHelper.consumeClick()) {
                waterBucketHelperEnabled = !waterBucketHelperEnabled;
                if (client.player != null) {
                    client.player.displayClientMessage(
                            Component.literal(
                                    "Water-bucket helper " + (waterBucketHelperEnabled ? "enabled." : "disabled.")
                            ),
                            true
                    );
                }
            }

            while (selectWaterBucket.consumeClick()) {
                if (client.player == null || !waterBucketHelperEnabled) {
                    continue;
                }

                int waterBucketSlot = -1;
                for (int slot = 0; slot < 9; slot++) {
                    if (client.player.getInventory().getItem(slot).is(Items.WATER_BUCKET)) {
                        waterBucketSlot = slot;
                        break;
                    }
                }

                if (waterBucketSlot == -1) {
                    client.player.displayClientMessage(
                            Component.literal("No water bucket in your hotbar."),
                            true
                    );
                    continue;
                }

                client.player.getInventory().setSelectedSlot(waterBucketSlot);
                client.player.displayClientMessage(
                        Component.literal("Water bucket selected. Place it yourself."),
                        true
                );
            }
        });

        LOGGER.info("OmniBox PvP & Optimizer initialized for Minecraft 1.21.11.");
    }
}
