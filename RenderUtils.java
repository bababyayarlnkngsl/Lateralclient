package com.lateral.client;

import net.minecraft.client.gui.DrawContext;

public class RenderUtils {
    /**
     * Kenarları yuvarlatılmış (rounded) dikdörtgen çizer.
     */
    public static void drawRoundedRect(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        context.fill(x + radius, y, x + width - radius, y + height, color);
        context.fill(x, y + radius, x + radius, y + height - radius, color);
        context.fill(x + width - radius, y + radius, x + width, y + height - radius, color);

        for (int i = 0; i < radius; i++) {
            int offset = radius - (int) Math.sqrt(radius * radius - (radius - i) * (radius - i));
            context.fill(x + offset, y + i, x + radius, y + i + 1, color);
            context.fill(x + width - radius, y + i, x + width - offset, y + i + 1, color);
            context.fill(x + offset, y + height - i - 1, x + radius, y + height - i, color);
            context.fill(x + width - radius, y + height - i - 1, x + width - offset, y + height - i, color);
        }
    }

    /**
     * Yatay mavi renk geçişli (gradient) yuvarlatılmış dikdörtgen çizer.
     */
    public static void drawRoundedGradientRect(DrawContext context, int x, int y, int width, int height, int radius, int colorLeft, int colorRight) {
        for (int i = 0; i < width; i++) {
            float ratio = (float) i / Math.max(1, width - 1);
            int color = lerpColor(colorLeft, colorRight, ratio);

            int topOffset = 0;
            if (i < radius) {
                topOffset = radius - (int) Math.sqrt(radius * radius - (radius - i) * (radius - i));
            } else if (i >= width - radius) {
                int dx = i - (width - radius - 1);
                topOffset = radius - (int) Math.sqrt(radius * radius - dx * dx);
            }

            context.fill(x + i, y + topOffset, x + i + 1, y + height - topOffset, color);
        }
    }

    /**
     * Mavi renk geçişli (gradient) yazı çizer.
     */
    public static void drawGradientText(DrawContext context, net.minecraft.client.font.TextRenderer textRenderer, String text, int x, int y, int colorLeft, int colorRight) {
        int currentX = x;
        int len = Math.max(1, text.length() - 1);
        for (int i = 0; i < text.length(); i++) {
            String ch = String.valueOf(text.charAt(i));
            int color = lerpColor(colorLeft, colorRight, (float) i / len);
            context.drawTextWithShadow(textRenderer, ch, currentX, y, color);
            currentX += textRenderer.getWidth(ch);
        }
    }

    public static int lerpColor(int c1, int c2, float t) {
        int a1 = (c1 >> 24) & 0xFF, r1 = (c1 >> 16) & 0xFF, g1 = (c1 >> 8) & 0xFF, b1 = c1 & 0xFF;
        int a2 = (c2 >> 24) & 0xFF, r2 = (c2 >> 16) & 0xFF, g2 = (c2 >> 8) & 0xFF, b2 = c2 & 0xFF;

        int a = (int) (a1 + (a2 - a1) * t);
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int b = (int) (b1 + (b2 - b1) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
