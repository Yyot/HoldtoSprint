package holdtosprint;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

final class ClientHooks {
    private static final KeyMapping MENU_KEY = new KeyMapping(
            "key.holdtosprint.menu", InputConstants.Type.KEYBOARD, 18, KeyMapping.Category.MISC);
    private static final KeyMapping TOGGLE_KEY = new KeyMapping(
            "key.holdtosprint.toggle", InputConstants.Type.KEYBOARD, 14, KeyMapping.Category.MISC);

    private static int held;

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
            Config.save();
        }
        while (MENU_KEY.consumeClick()) {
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
