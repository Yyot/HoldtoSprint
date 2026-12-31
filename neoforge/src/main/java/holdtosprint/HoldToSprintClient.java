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
            Identifier.fromNamespaceAndPath("holdtosprint", "hold_to_sprint"));

    private static KeyMapping openSettingsKey;
    private static KeyMapping toggleKey;
    private static int held;
    private static boolean keepRunningActive;
    private static boolean sprintRequested;
    private static boolean waitForDirectionalRelease;
    private static boolean autoRunOwnsForwardKey;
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

    private static void releaseAutoRunForward(Minecraft minecraft) {
        if (autoRunOwnsForwardKey) {
            // Release only the forward state introduced by Auto Run.
            minecraft.options.keyUp.setDown(false);
            autoRunOwnsForwardKey = false;
        }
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
                if (!Config.enabled) {
                    keepRunningActive = false;
                    releaseAutoRunForward(minecraft);
                }
                Config.save();

                Component status = Component.literal("Hold to Sprint: " + (Config.enabled ? "ON" : "OFF"))
                        .withStyle(ChatFormatting.GRAY);
                if (minecraft.player != null) minecraft.gui.hud.setOverlayMessage(status, false);
            }
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            held = 0;
            keepRunningActive = false;
            releaseAutoRunForward(minecraft);
            sprintRequested = false;
            waitForDirectionalRelease = false;
            previousUp = previousDown = previousLeft = previousRight = false;
            return;
        }

        boolean physicalUp = minecraft.options.keyUp.isDown() && !autoRunOwnsForwardKey;
        boolean down = minecraft.options.keyDown.isDown();
        boolean left = minecraft.options.keyLeft.isDown();
        boolean right = minecraft.options.keyRight.isDown();
        boolean up = physicalUp || autoRunOwnsForwardKey;
        boolean directionalInput = up || down || left || right;

        previousUp = up;
        previousDown = down;
        previousLeft = left;
        previousRight = right;

        if (!Config.enabled) {
            held = 0;
            keepRunningActive = false;
            releaseAutoRunForward(minecraft);
            sprintRequested = false;
            waitForDirectionalRelease = false;
            // Leave vanilla movement and sprint input untouched while disabled.
            return;
        }

        if (keepRunningActive) {
            if (!Config.keepRunning || minecraft.gui.screen() != null || !player.isAlive()) {
                keepRunningActive = false;
                releaseAutoRunForward(minecraft);
                held = 0;
                sprintRequested = false;
                waitForDirectionalRelease = false;
                return;
            }
            // Other WASD directions cancel Auto Run without taking ownership of W.
            if (down || left || right) {
                keepRunningActive = false;
                releaseAutoRunForward(minecraft);
                held = 0;
                sprintRequested = false;
                waitForDirectionalRelease = true;
                return;
            }

            // Auto Run owns forward only while physical W is not held.
            if (physicalUp) {
                // The physical W key already supplies forward input; do not latch it
                // as synthetic input when the player releases W.
                autoRunOwnsForwardKey = false;
            } else {
                minecraft.options.keyUp.setDown(true);
                autoRunOwnsForwardKey = true;
            }
            boolean interrupted = player.isShiftKeyDown() || player.isUsingItem();
            boolean hasFood = player.getFoodData().getFoodLevel() > 6 || player.getAbilities().mayfly;
            boolean waterOk = !player.isInWater() || (Config.swim && player.isUnderWater());
            if (hasFood && waterOk && !interrupted && !player.horizontalCollision) {
                player.setSprinting(true);
                sprintRequested = true;
            } else {
                sprintRequested = false;
            }
            return;
        }

        if (waitForDirectionalRelease) {
            if (directionalInput) {
                return;
            }
            waitForDirectionalRelease = false;
            sprintRequested = false;
            held = 0;
        }

        if (!physicalUp) {
            held = 0;
            sprintRequested = false;
            return;
        }

        boolean interrupted = player.isShiftKeyDown() || player.isUsingItem();
        if (interrupted || player.horizontalCollision) {
            sprintRequested = false;
        }
        if ((interrupted && Config.resetOnStop) || (player.horizontalCollision && Config.resetOnWall && !Config.keepRunning)) {
            held = 0;
            return;
        }

        if (held < Math.round(Config.delay * 20.0)) {
            held++;
            return;
        }

        boolean hasFood = player.getFoodData().getFoodLevel() > 6 || player.getAbilities().mayfly;
        boolean waterOk = !player.isInWater() || (Config.swim && player.isUnderWater());
        if (!hasFood || !waterOk) {
            sprintRequested = false;
        }
        if (hasFood && waterOk && !interrupted && !sprintRequested && !player.isSprinting() && !player.horizontalCollision) {
            player.setSprinting(true);
            sprintRequested = true;
        }

        // Auto Run is movement, not merely a sprint-state toggle. Start it after the
        // configured forward-input delay even if the player was already sprinting
        // (or cannot currently sprint because of hunger or water conditions).
        if (Config.keepRunning && !interrupted) {
            keepRunningActive = true;
            if (physicalUp) {
                // The physical W key already supplies forward input; do not latch it
                // as synthetic input when the player releases W.
                autoRunOwnsForwardKey = false;
            } else {
                minecraft.options.keyUp.setDown(true);
                autoRunOwnsForwardKey = true;
            }
            if (hasFood && waterOk && !player.horizontalCollision) {
                player.setSprinting(true);
                sprintRequested = true;
            }
        }
    }
}
