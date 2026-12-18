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
    private static final SprintController SPRINT_CONTROLLER = new SprintController();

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
                if (!Config.enabled) SPRINT_CONTROLLER.cancelAutoRun();
                Config.save();

                Component status = Component.translatable(Config.enabled ? "message.holdtosprint.enabled" : "message.holdtosprint.disabled")
                        .withStyle(ChatFormatting.GRAY);
                if (minecraft.player != null) minecraft.gui.hud.setOverlayMessage(status, false);
            }
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            SPRINT_CONTROLLER.tick(SprintController.Input.noPlayer());
            return;
        }

        boolean shouldSprint = SPRINT_CONTROLLER.tick(new SprintController.Input(
                true, Config.enabled,
                minecraft.options.keyUp.isDown(), minecraft.options.keyDown.isDown(),
                minecraft.options.keyLeft.isDown(), minecraft.options.keyRight.isDown(),
                player.isShiftKeyDown(), player.isUsingItem(), player.horizontalCollision,
                Config.resetOnStop, Config.resetOnWall, Math.round(Config.delay * 20.0),
                player.getFoodData().getFoodLevel(), player.getAbilities().mayfly,
                player.isInWater(), Config.swim, player.isUnderWater(),
                player.isSprinting(), Config.keepRunning));
        if (shouldSprint) player.setSprinting(true);
    }
}
