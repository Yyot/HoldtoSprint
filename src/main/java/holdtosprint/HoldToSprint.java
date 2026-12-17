package holdtosprint;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class HoldToSprint implements ClientModInitializer {
    static Minecraft client;

    private static final KeyMapping.Category KEY_CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("holdtosprint", "controls"));

    private KeyMapping openSettingsKey;
    private KeyMapping toggleKey;
    private int held;
    private boolean keepRunningActive;
    private boolean previousUp;
    private boolean previousDown;
    private boolean previousLeft;
    private boolean previousRight;

    @Override
    public void onInitializeClient() {
        Config.load();

        openSettingsKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.holdtosprint.open_settings", InputConstants.Type.KEYBOARD,
                        InputConstants.KEY_O, KEY_CATEGORY));
        toggleKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.holdtosprint.toggle", InputConstants.Type.KEYBOARD, 14, KEY_CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(Minecraft minecraft) {
        client = minecraft;

        while (openSettingsKey.consumeClick()) {
            if (!(minecraft.gui.screen() instanceof SettingsScreen)) {
                minecraft.setScreenAndShow(new SettingsScreen(minecraft.gui.screen()));
            }
        }

        while (toggleKey.consumeClick()) {
            Config.enabled = !Config.enabled;
            if (!Config.enabled) {
                keepRunningActive = false;
            }
            Config.save();

            Component status = Component.literal("Hold to Sprint: ")
                    .withStyle(ChatFormatting.WHITE)
                    .append(Component.literal(Config.enabled ? "ON" : "OFF")
                            .withStyle(Config.enabled ? ChatFormatting.GREEN : ChatFormatting.RED));
            minecraft.gui.setOverlayMessage(status, false);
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
            if (Config.keepRunning) {
                keepRunningActive = true;
            }
        }
    }
}
