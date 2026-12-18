package holdtosprint;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

final class FabricTick {
    private static final SprintController CONTROLLER = new SprintController();

    private FabricTick() {}

    static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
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
