package com.shadowesp;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ShadowESPScreen extends Screen {

    public ShadowESPScreen() {
        super(Text.literal("ShadowESP"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        int left = centerX - 120;
        int top = centerY - 90;
        int right = centerX + 120;
        int bottom = centerY + 90;

        // Ciemne tło
        context.fill(left, top, right, bottom, 0xEE101010);

        // Czerwone obramowanie
        context.fill(left, top, right, top + 2, 0xFFFF2222);
        context.fill(left, bottom - 2, right, bottom, 0xFFFF2222);
        context.fill(left, top, left + 2, bottom, 0xFFFF2222);
        context.fill(right - 2, top, right, bottom, 0xFFFF2222);

        // Tytuł
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            "ShadowESP",
            centerX,
            top + 15,
            0xFFFF3333
        );

        // Funkcje
        context.drawTextWithShadow(
            this.textRenderer, "Player ESP", left + 15, top + 55, 0xFFFFFFFF
        );

        context.drawTextWithShadow(
            this.textRenderer, "Chest ESP", left + 15, top + 85, 0xFFFFFFFF
        );

        context.drawTextWithShadow(
            this.textRenderer, "Item ESP", left + 15, top + 115, 0xFFFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
