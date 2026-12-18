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
    private final SprintController sprintController = new SprintController();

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
            Config.save();

            Component status = Component.translatable(Config.enabled ? "message.holdtosprint.enabled" : "message.holdtosprint.disabled")
                    .withStyle(ChatFormatting.GRAY);
            if (minecraft.player != null) {
                minecraft.gui.hud.setOverlayMessage(status, false);
            }
        }

        LocalPlayer player = minecraft.player;
        if (player == null) {
            sprintController.tick(SprintController.Input.noPlayer());
            return;
        }

        boolean shouldSprint = sprintController.tick(new SprintController.Input(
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
