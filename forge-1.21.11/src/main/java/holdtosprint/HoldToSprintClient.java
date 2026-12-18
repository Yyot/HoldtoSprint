package holdtosprint;

import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

final class HoldToSprintClient {
    static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("holdtosprint", "controls"));
    static KeyMapping openSettingsKey, toggleKey;
    private static final SprintController CONTROLLER = new SprintController();

    private HoldToSprintClient() {}

    static void createKeys() {
        openSettingsKey = new KeyMapping("key.holdtosprint.open_settings",
                InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_O, CATEGORY);
        toggleKey = new KeyMapping("key.holdtosprint.toggle",
                InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_BACKSPACE, CATEGORY);
    }

    static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (openSettingsKey != null) {
            while (openSettingsKey.consumeClick()) {
                if (!(minecraft.screen instanceof SettingsScreen)) {
                    minecraft.setScreen(new SettingsScreen(minecraft.screen));
                }
            }
        }
        if (toggleKey != null) {
            while (toggleKey.consumeClick()) {
                Config.enabled = !Config.enabled;
                Config.save();
                if (minecraft.player != null) {
                    minecraft.player.displayClientMessage(
                            Component.translatable(Config.enabled ? "message.holdtosprint.enabled"
                                    : "message.holdtosprint.disabled").withStyle(ChatFormatting.GRAY), true);
                }
            }
        }
        LocalPlayer player = minecraft.player;
        if (player == null) {
            CONTROLLER.tick(SprintController.Input.noPlayer());
            return;
        }
        boolean shouldSprint = CONTROLLER.tick(new SprintController.Input(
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
