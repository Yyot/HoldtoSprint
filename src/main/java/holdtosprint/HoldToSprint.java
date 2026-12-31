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
            Identifier.fromNamespaceAndPath("holdtosprint", "hold_to_sprint"));

    private KeyMapping openSettingsKey;
    private KeyMapping toggleKey;
    private int held;
    private boolean keepRunningActive;
    private boolean sprintRequested;
    private boolean previousUp;
    private boolean previousDown;
    private boolean previousLeft;
    private boolean previousRight;
    private boolean waitForDirectionalRelease;
    private boolean autoRunOwnsForwardKey;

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

    private void releaseAutoRunForward(Minecraft minecraft) {
        if (autoRunOwnsForwardKey) {
            // Release only the forward state that Auto Run introduced.
            minecraft.options.keyUp.setDown(false);
            autoRunOwnsForwardKey = false;
        }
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
                releaseAutoRunForward(minecraft);
            }
            Config.save();

            Component status = Component.literal("Hold to Sprint: " + (Config.enabled ? "ON" : "OFF"))
                    .withStyle(ChatFormatting.GRAY);
            if (minecraft.player != null) {
                minecraft.gui.hud.setOverlayMessage(status, false);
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
            // Do not touch keySprint or sprint state while disabled. Vanilla owns
            // both physical forward and sprint input in this mode.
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
            // Other WASD directions cancel Auto Run; restore the physical W state.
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

        // Auto Run is continuous forward movement, not just a sprint-state toggle.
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
