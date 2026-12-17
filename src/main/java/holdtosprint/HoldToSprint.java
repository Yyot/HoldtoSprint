package holdtosprint;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public class HoldToSprint implements ClientModInitializer {
    static Minecraft client;

    private KeyMapping menuKey;
    private KeyMapping toggleKey;
    private int held;

    @Override
    public void onInitializeClient() {
        Config.load();
        // Default key codes (18 and 14) are kept exactly as found in the compiled mod.
        menuKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.holdtosprint.menu", InputConstants.Type.KEYBOARD, 18, KeyMapping.Category.MISC));
        toggleKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.holdtosprint.toggle", InputConstants.Type.KEYBOARD, 14, KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(Minecraft minecraft) {
        client = minecraft;

        while (toggleKey.consumeClick()) {
            Config.enabled = !Config.enabled;
            Config.save();
        }
        while (menuKey.consumeClick()) {
            minecraft.setScreenAndShow(new SettingsScreen());
        }

        LocalPlayer player = minecraft.player;
        if (player == null || !Config.enabled || !minecraft.options.keyUp.isDown()) {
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
        }
    }
}
