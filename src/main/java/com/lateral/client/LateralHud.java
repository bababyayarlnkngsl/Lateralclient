package com.lateral.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class LateralHud implements HudRenderCallback {
    public static boolean showHud = true;
    public static boolean fullbright = false;
    public static boolean fpsBoost = true;

    private static final int BLUE_START = 0xFF38BDF8; // Açık Gök Mavisi
    private static final int BLUE_END = 0xFF2563EB;   // Koyu Elektrik Mavisi

    @Override
    public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
        if (!showHud) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        int fps = client.getCurrentFps();
        int ping = 0;
        if (client.getNetworkHandler() != null && client.getNetworkHandler().getPlayerListEntry(client.player.getUuid()) != null) {
            ping = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid()).getLatency();
        }

        String text = "Lateral  •  " + fps + " FPS  •  " + ping + "ms";
        int textWidth = client.textRenderer.getWidth(text);

        int x = 8;
        int y = 8;
        int padX = 10;
        int padY = 5;

        // Koyu mavi geçişli arka plan kutusu
        RenderUtils.drawRoundedGradientRect(context, x, y, textWidth + padX * 2, 18, 6, 0xCC0F172A, 0xCC1E3A8A);
        // Mavi geçişli Lateral yazısı
        RenderUtils.drawGradientText(context, client.textRenderer, text, x + padX, y + padY, BLUE_START, 0xFF93C5FD);
    }
}
