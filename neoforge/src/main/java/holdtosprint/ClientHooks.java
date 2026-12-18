package holdtosprint;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

final class ClientHooks {
    private static final KeyMapping MENU_KEY = new KeyMapping(
            "key.holdtosprint.open_settings", InputConstants.Type.KEYBOARD, 79, KeyMapping.Category.MISC);
    private static final KeyMapping TOGGLE_KEY = new KeyMapping(
            "key.holdtosprint.toggle", InputConstants.Type.KEYBOARD, 14, KeyMapping.Category.MISC);

    private static int held;
    private static boolean keepRunningActive;
    private static boolean previousUp;
    private static boolean previousDown;
    private static boolean previousLeft;
    private static boolean previousRight;

    private ClientHooks() {
    }

    static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(MENU_KEY);
        event.register(TOGGLE_KEY);
    }

    static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        while (TOGGLE_KEY.consumeClick()) {
            Config.enabled = !Config.enabled;
            if (!Config.enabled) {
                keepRunningActive = false;
            }
            Config.save();

            Component status = Component.literal("Hold to Sprint: " + (Config.enabled ? "ON" : "OFF"))
                    .withStyle(ChatFormatting.GRAY);
            if (minecraft.player != null) {
                minecraft.gui.hud.setOverlayMessage(status, false);
            }
        }
        while (MENU_KEY.consumeClick()) {
            if (!(minecraft.screen instanceof SettingsScreen)) {
                minecraft.setScreenAndShow(new SettingsScreen(minecraft.screen));
            }
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            held = 0;
            keepRunningActive = false;
            previousUp = previousDown = previousLeft = previousRight = false;
            return;
        }

        boolean up = minecraft.options.keyUp.isDown();
        boolean down = minecraft.options.keyDown.isDown();
        boolean left = minecraft.options.keyLeft.isDown();
        boolean right = minecraft.options.keyRight.isDown();

        boolean directionalPressed = (up && !previousUp) || (down && !previousDown)
                || (left && !previousLeft) || (right && !previousRight);

        previousUp = up;
        previousDown = down;
        previousLeft = left;
        previousRight = right;

        if (!Config.enabled) {
            held = 0;
            keepRunningActive = false;
            return;
        }

        if (keepRunningActive) {
            if (!Config.keepRunning || directionalPressed) {
                keepRunningActive = false;
                held = 0;
                return;
            }
            player.setSprinting(true);
            return;
        }

        if (!up) {
            held = 0;
            return;
        }

        boolean interrupted = player.isShiftKeyDown() || player.isUsingItem();
        if ((interrupted && Config.resetOnStop) || (player.horizontalCollision && Config.resetOnWall)) {
            held = 0;
            return;
        }

        if (held < Math.round(Config.delay * 20.0)) {
            held++;
            return;
        }

        boolean hasFood = player.getFoodData().getFoodLevel() > 6 || player.getAbilities().mayfly;
        boolean waterOk = !player.isInWater() || (Config.swim && player.isUnderWater());
        if (hasFood && waterOk && !interrupted && !player.isSprinting() && !player.horizontalCollision) {
            player.setSprinting(true);
            if (Config.keepRunning) {
                keepRunningActive = true;
            }
        }
    }
}
