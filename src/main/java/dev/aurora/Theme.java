package dev.aurora;

import net.minecraft.client.gui.DrawContext;

public final class Theme {
    public static final int BG = 0xE6101014;
    public static final int HEADER = 0xFF17171D;
    public static final int TEXT = 0xFFFFFFFF;
    public static final int GRAY = 0xFF8A8A96;

    /** Фиолетово-голубой перелив; offset сдвигает фазу между строками. */
    public static int accent(int offset) {
        double t = (Math.sin((System.currentTimeMillis() + offset * 150L) / 600.0) + 1) / 2;
        int r = (int) (140 + (80 - 140) * t);
        int g = (int) (90 + (180 - 90) * t);
        return 0xFF000000 | (r << 16) | (g << 8) | 255;
    }

    /** Прямоугольник со скруглёнными (на 2 пикселя) углами. */
    public static void panel(DrawContext c, int x, int y, int w, int h, int color) {
        c.fill(x + 2, y, x + w - 2, y + 1, color);
        c.fill(x + 1, y + 1, x + w - 1, y + 2, color);
        c.fill(x, y + 2, x + w, y + h - 2, color);
        c.fill(x + 1, y + h - 2, x + w - 1, y + h - 1, color);
        c.fill(x + 2, y + h - 1, x + w - 2, y + h, color);
    }
}
