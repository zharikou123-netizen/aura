package dev.aurora;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class ClickGui extends Screen {
    private static final String[] CATEGORIES = {"HUD", "Visuals", "Movement"};
    private static final int W = 110;
    private static final int ROW = 18;

    public ClickGui() {
        super(Text.literal("Aurora"));
    }

    private int left() {
        return (width - CATEGORIES.length * (W + 8) + 8) / 2;
    }

    @Override
    public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
        c.fill(0, 0, width, height, 0x90000000);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        int x = left();
        for (String category : CATEGORIES) {
            Theme.panel(c, x, 40, W, 22, Theme.HEADER);
            c.drawCenteredTextWithShadow(textRenderer, category, x + W / 2, 47, Theme.TEXT);
            c.fill(x + 8, 60, x + W - 8, 61, Theme.accent(0));
            int y = 64;
            int i = 0;
            for (Module m : Module.values()) {
                if (!m.category.equals(category)) continue;
                boolean hover = mouseX >= x && mouseX < x + W && mouseY >= y && mouseY < y + ROW;
                c.fill(x, y, x + W, y + ROW, hover ? 0xF0222230 : Theme.BG);
                if (m.enabled) c.fill(x, y, x + 2, y + ROW, Theme.accent(i));
                c.drawText(textRenderer, m.title, x + 8, y + 5, m.enabled ? Theme.accent(i) : Theme.GRAY, true);
                y += ROW;
                i++;
            }
            x += W + 8;
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) return false;
        int x = left();
        for (String category : CATEGORIES) {
            int y = 64;
            for (Module m : Module.values()) {
                if (!m.category.equals(category)) continue;
                if (click.x() >= x && click.x() < x + W && click.y() >= y && click.y() < y + ROW) {
                    m.enabled = !m.enabled;
                    Config.save();
                    return true;
                }
                y += ROW;
            }
            x += W + 8;
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
