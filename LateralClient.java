package com.lateral.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class LateralClient implements ClientModInitializer {
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register(new LateralHud());

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.lateral.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.lateral.client"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                client.setScreen(new LateralScreen());
            }

            if (client.options != null) {
                if (LateralHud.fullbright) {
                    client.options.getGamma().setValue(10.0);
                }
                if (LateralHud.fpsBoost && client.options.getParticles().getValue() != ParticlesMode.MINIMAL) {
                    client.options.getParticles().setValue(ParticlesMode.MINIMAL);
                }
            }
        });
    }
}
