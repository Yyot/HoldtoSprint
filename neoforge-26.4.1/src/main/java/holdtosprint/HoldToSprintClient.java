package holdtosprint;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

final class HoldToSprintClient {
    private static final KeyMapping.Category KEY_CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("holdtosprint", "controls"));

    private static KeyMapping openSettingsKey;
    private static KeyMapping toggleKey;
    private static int held;
    private static boolean keepRunningActive;
    private static boolean previousUp;
    private static boolean previousDown;
    private static boolean previousLeft;
    private static boolean previousRight;

    private HoldToSprintClient() {}

    static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.registerCategory(KEY_CATEGORY);
        openSettingsKey = new KeyMapping("key.holdtosprint.open_settings",
                InputConstants.Type.KEYBOARD, InputConstants.KEY_O, KEY_CATEGORY);
        toggleKey = new KeyMapping("key.holdtosprint.toggle",
                InputConstants.Type.KEYBOARD, 14, KEY_CATEGORY);
        event.register(openSettingsKey);
        event.register(toggleKey);
    }

    static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        if (openSettingsKey != null) {
            while (openSettingsKey.consumeClick()) {
                if (!(minecraft.gui.screen() instanceof SettingsScreen)) {
                    minecraft.setScreenAndShow(new SettingsScreen(minecraft.gui.screen()));
                }
            }
        }

        if (toggleKey != null) {
            while (toggleKey.consumeClick()) {
                Config.enabled = !Config.enabled;
                if (!Config.enabled) keepRunningActive = false;
                Config.save();

                Component status = Component.translatable(Config.enabled ? "message.holdtosprint.enabled" : "message.holdtosprint.disabled")
                        .withStyle(ChatFormatting.GRAY);
                if (minecraft.player != null) minecraft.gui.hud.setOverlayMessage(status, false);
            }
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            held = 0;
            keepRunningActive = false;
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
            if (Config.keepRunning) keepRunningActive = true;
        }
    }
}
