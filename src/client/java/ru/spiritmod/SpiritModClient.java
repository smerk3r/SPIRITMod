package ru.spiritmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public final class SpiritModClient implements ClientModInitializer {
    private static KeyMapping openMenu;
    private static KeyMapping autoSprintKey;

    @Override
    public void onInitializeClient() {
        SpiritConfig.load();
        openMenu = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.spiritmod.open_menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));
        autoSprintKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.spiritmod.auto_sprint", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_CONTROL, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) client.setScreen(new SpiritScreen());
            if (client.player != null && SpiritConfig.autoSprint) {
                boolean moving = client.player.input.forwardImpulse > 0.0F;
                client.options.keySprint.setDown(autoSprintKey.isDown() && moving);
            }
        });
    }
}
