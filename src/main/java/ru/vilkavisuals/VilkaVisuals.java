package ru.vilkavisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class VilkaVisuals implements ClientModInitializer {

    private static final int PURPLE = 0xFF9B59FF;
    private static final int BACKGROUND = 0xCC171020;
    private static final int WHITE = 0xFFFFFFFF;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            renderHud(drawContext);
        });
    }

    private void renderHud(DrawContext context) {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null || mc.world == null) {
            return;
        }

        int x = 10;
        int y = 10;
        int width = 125;
        int height = 65;

        // Фон панели
        context.fill(x, y, x + width, y + height, BACKGROUND);

        // Фиолетовая полоса
        context.fill(x, y, x + 3, y + height, PURPLE);

        // Заголовок
        context.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("VILKA VISUALS"),
                x + 9, y + 7, PURPLE
        );

        // FPS
        context.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("FPS: " + mc.getCurrentFps()),
                x + 9, y + 23, WHITE
        );

        // Ping
        var entry = mc.player.networkHandler
                .getPlayerListEntry(mc.player.getUuid());

        int ping = entry != null ? entry.getLatency() : 0;

        context.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("Ping: " + ping + " ms"),
                x + 9, y + 36, WHITE
        );

        // Координаты
        String coords = String.format(
                "XYZ: %d %d %d",
                (int) mc.player.getX(),
                (int) mc.player.getY(),
                (int) mc.player.getZ()
        );

        context.drawTextWithShadow(
                mc.textRenderer,
                Text.literal(coords),
                x + 9, y + 49, WHITE
        );
    }
}
