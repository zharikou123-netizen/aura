package dev.aurora;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class Hud {
    public static void render(DrawContext c) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        TextRenderer font = mc.textRenderer;
        int sw = c.getScaledWindowWidth();
        int sh = c.getScaledWindowHeight();

        if (Module.WATERMARK.enabled) {
            int ping = 0;
            if (mc.getNetworkHandler() != null) {
                PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (entry != null) ping = entry.getLatency();
            }
            String info = " | " + mc.getCurrentFps() + " fps | " + ping + " ms";
            int nameW = font.getWidth("AURORA");
            Theme.panel(c, 4, 4, nameW + font.getWidth(info) + 12, 17, Theme.BG);
            c.drawText(font, "AURORA", 10, 9, Theme.accent(0), true);
            c.drawText(font, info, 10 + nameW, 9, Theme.TEXT, true);
        }

        if (Module.ARRAY_LIST.enabled) {
            List<Module> on = Arrays.stream(Module.values())
                    .filter(m -> m.enabled)
                    .sorted(Comparator.comparingInt((Module m) -> font.getWidth(m.title)).reversed())
                    .toList();
            int y = 4;
            int i = 0;
            for (Module m : on) {
                int w = font.getWidth(m.title);
                c.fill(sw - w - 10, y, sw - 2, y + 12, Theme.BG);
                c.fill(sw - 2, y, sw, y + 12, Theme.accent(i));
                c.drawText(font, m.title, sw - w - 6, y + 2, Theme.accent(i), true);
                y += 12;
                i++;
            }
        }

        if (Module.COORDS.enabled) {
            String pos = "XYZ " + mc.player.getBlockX() + " " + mc.player.getBlockY() + " " + mc.player.getBlockZ();
            Theme.panel(c, 4, sh - 20, font.getWidth(pos) + 12, 16, Theme.BG);
            c.drawText(font, pos, 10, sh - 16, Theme.TEXT, true);
        }

        if (Module.ARMOR.enabled) {
            EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
            int x = sw / 2 + 10;
            for (EquipmentSlot slot : slots) {
                ItemStack stack = mc.player.getEquippedStack(slot);
                if (stack.isEmpty()) continue;
                c.drawItem(stack, x, sh - 56);
                c.drawStackOverlay(font, stack, x, sh - 56);
                x += 18;
            }
        }

        if (Module.POTIONS.enabled) {
            int y = 26;
            for (StatusEffectInstance effect : mc.player.getStatusEffects()) {
                int sec = effect.getDuration() / 20;
                String time = effect.isInfinite() ? "∞" : String.format("%d:%02d", sec / 60, sec % 60);
                String line = effect.getEffectType().value().getName().getString()
                        + " " + (effect.getAmplifier() + 1) + "  " + time;
                Theme.panel(c, 4, y, font.getWidth(line) + 12, 14, Theme.BG);
                c.drawText(font, line, 10, y + 3, Theme.TEXT, true);
                y += 16;
            }
        }

        // Только то существо, на которое вы сами навели прицел
        if (Module.TARGET.enabled && mc.targetedEntity instanceof LivingEntity target) {
            int x = sw / 2 + 20;
            int y = sh / 2 + 14;
            float ratio = Math.max(0, Math.min(1, target.getHealth() / target.getMaxHealth()));
            Theme.panel(c, x, y, 120, 34, Theme.BG);
            c.drawText(font, font.trimToWidth(target.getName().getString(), 108), x + 6, y + 6, Theme.TEXT, true);
            c.drawText(font, String.format("HP %.1f", target.getHealth()), x + 6, y + 17, Theme.GRAY, true);
            c.fill(x + 6, y + 28, x + 114, y + 30, Theme.HEADER);
            c.fill(x + 6, y + 28, x + 6 + (int) (108 * ratio), y + 30, Theme.accent(0));
        }

        if (Module.KEYSTROKES.enabled) {
            int x = 4;
            int y = sh - 72;
            key(c, font, "W", mc.options.forwardKey, x + 17, y);
            key(c, font, "A", mc.options.leftKey, x, y + 17);
            key(c, font, "S", mc.options.backKey, x + 17, y + 17);
            key(c, font, "D", mc.options.rightKey, x + 34, y + 17);
        }

        if (Module.CROSSHAIR.enabled) {
            c.fill(sw / 2 - 1, sh / 2 - 1, sw / 2 + 1, sh / 2 + 1, Theme.accent(0));
        }
    }

    private static void key(DrawContext c, TextRenderer font, String name, KeyBinding bind, int x, int y) {
        Theme.panel(c, x, y, 16, 16, bind.isPressed() ? Theme.accent(0) : Theme.BG);
        c.drawText(font, name, x + 5, y + 4, Theme.TEXT, true);
    }
}
