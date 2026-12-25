package com.bulbyash.nova;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ClickGui extends Screen {

    public ClickGui() {
        super(Component.literal("БУЛЬБЯЩ NOVA"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX,
                       int mouseY, float partialTick) {

        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int x = width / 2 - 180;
        int y = height / 2 - 110;

        graphics.fill(x, y, x + 360, y + 220, 0xEE10131F);
        graphics.fill(x, y, x + 360, y + 30, 0xFF7733DD);

        graphics.drawString(font, "BULBYASH NOVA",
                x + 12, y + 11, 0xFFFFFFFF);

        String[] modules = {
            "ESP", "Fullbright", "Tracers",
            "Sprint", "HUD", "Keystrokes"
        };

        for (int i = 0; i < modules.length; i++) {
            int bx = x + 15 + (i % 3) * 110;
            int by = y + 50 + (i / 3) * 65;

            graphics.fill(bx, by, bx + 100, by + 38,
                    0xFF252B40);

            graphics.drawString(font, modules[i],
                    bx + 8, by + 14, 0xFFFFFFFF);
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
