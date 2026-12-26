package com.lateral.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class LateralScreen extends Screen {
    // Mavi renk geçişli rahatlatıcı palet
    private static final int BG_OVERLAY = 0x88081120;
    private static final int PANEL_LEFT = 0xEE0F172A;      // Koyu lacivert
    private static final int PANEL_RIGHT = 0xEE172554;     // Gece mavisi
    private static final int CARD_OFF = 0xFF1E293B;        // Kapalı kart
    private static final int CARD_ON_LEFT = 0xFF0284C7;    // Açık kart sol (Gök mavisi)
    private static final int CARD_ON_RIGHT = 0xFF2563EB;   // Açık kart sağ (Koyu mavi)
    private static final int TEXT_MAIN = 0xFFF0F9FF;       // Buz beyazı
    private static final int TEXT_SUB = 0xFF93C5FD;        // Yumuşak açık mavi
    private static final int ACCENT_LEFT = 0xFF38BDF8;     // Parlak gök mavisi
    private static final int ACCENT_RIGHT = 0xFF3B82F6;    // Kraliyet mavisi

    private final List<ModuleItem> modules = new ArrayList<>();

    public LateralScreen() {
        super(Text.literal("Lateral Client"));
        modules.add(new ModuleItem("FPS Boost Engine", "Parçacıkları azaltır", LateralHud.fpsBoost));
        modules.add(new ModuleItem("Fullbright", "Gece net görüş", LateralHud.fullbright));
        modules.add(new ModuleItem("FPS & Ping HUD", "Sol üst bilgi kutusu", LateralHud.showHud));
        modules.add(new ModuleItem("Fast Entity Culling", "Görüş dışı gizleme", true));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, BG_OVERLAY);

        int panelW = 340;
        int panelH = 190;
        int startX = (this.width - panelW) / 2;
        int startY = (this.height - panelH) / 2;

        // Mavi geçişli ana yuvarlatılmış panel
        RenderUtils.drawRoundedGradientRect(context, startX, startY, panelW, panelH, 14, PANEL_LEFT, PANEL_RIGHT);

        // Mavi geçişli "Lateral Client" başlığı
        RenderUtils.drawGradientText(context, this.textRenderer, "Lateral Client", startX + 20, startY + 18, ACCENT_LEFT, ACCENT_RIGHT);
        context.drawTextWithShadow(this.textRenderer, "1.21.11 • FPS Boost UI", startX + 105, startY + 18, TEXT_SUB);

        int cardW = 142;
        int cardH = 44;
        int gapX = 16;
        int gapY = 12;

        for (int i = 0; i < modules.size(); i++) {
            ModuleItem mod = modules.get(i);
            int col = i % 2;
            int row = i / 2;

            int cx = startX + 20 + col * (cardW + gapX);
            int cy = startY + 48 + row * (cardH + gapY);

            if (mod.enabled) {
                RenderUtils.drawRoundedGradientRect(context, cx, cy, cardW, cardH, 10, CARD_ON_LEFT, CARD_ON_RIGHT);
            } else {
                RenderUtils.drawRoundedRect(context, cx, cy, cardW, cardH, 10, CARD_OFF);
            }

            context.drawTextWithShadow(this.textRenderer, mod.name, cx + 10, cy + 10, TEXT_MAIN);
            context.drawTextWithShadow(this.textRenderer, mod.desc, cx + 10, cy + 25, TEXT_SUB);

            int dotColor = mod.enabled ? 0xFFE0F2FE : 0xFF475569;
            RenderUtils.drawRoundedRect(context, cx + cardW - 16, cy + 12, 8, 8, 4, dotColor);
        }

        context.drawTextWithShadow(this.textRenderer, "Kapatmak için ESC tuşuna bas", startX + 20, startY + panelH - 18, TEXT_SUB);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int panelW = 340;
            int panelH = 190;
            int startX = (this.width - panelW) / 2;
            int startY = (this.height - panelH) / 2;

            int cardW = 142;
            int cardH = 44;
            int gapX = 16;
            int gapY = 12;

            for (int i = 0; i < modules.size(); i++) {
                ModuleItem mod = modules.get(i);
                int col = i % 2;
                int row = i / 2;

                int cx = startX + 20 + col * (cardW + gapX);
                int cy = startY + 48 + row * (cardH + gapY);

                if (mouseX >= cx && mouseX <= cx + cardW && mouseY >= cy && mouseY <= cy + cardH) {
                    mod.enabled = !mod.enabled;
                    if (mod.name.equals("FPS & Ping HUD")) LateralHud.showHud = mod.enabled;
                    if (mod.name.equals("Fullbright")) LateralHud.fullbright = mod.enabled;
                    if (mod.name.equals("FPS Boost Engine")) LateralHud.fpsBoost = mod.enabled;
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    public static class ModuleItem {
        public String name;
        public String desc;
        public boolean enabled;

        public ModuleItem(String name, String desc, boolean enabled) {
            this.name = name;
            this.desc = desc;
            this.enabled = enabled;
        }
    }
}
