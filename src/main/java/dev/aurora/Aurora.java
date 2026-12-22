package dev.aurora;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class Aurora implements ClientModInitializer {
    private boolean shiftWasDown;

    @Override
    public void onInitializeClient() {
        Config.load();
        HudElementRegistry.addLast(Identifier.of("aurora", "hud"), (context, tickCounter) -> Hud.render(context));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            boolean down = GLFW.glfwGetKey(mc.getWindow().getHandle(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (down && !shiftWasDown && mc.currentScreen == null && mc.player != null) {
                mc.setScreen(new ClickGui());
            }
            shiftWasDown = down;

            if (Module.SPRINT.enabled && mc.player != null && mc.options.forwardKey.isPressed()
                    && !mc.player.isSneaking() && !mc.player.horizontalCollision
                    && !mc.player.isUsingItem() && mc.player.getHungerManager().getFoodLevel() > 6) {
                mc.player.setSprinting(true);
            }
        });
    }
}
