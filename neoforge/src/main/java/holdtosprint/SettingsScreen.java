package holdtosprint;

import java.util.function.BooleanSupplier;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class SettingsScreen extends Screen {
    private static final int BUTTON_WIDTH = 250;
    private static final int ROW_HEIGHT = 24;

    private final Screen parent;
    private int buttonX;
    private int firstRowY;

    SettingsScreen(Screen parent) {
        super(Component.literal("Hold to Sprint"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        buttonX = this.width / 2 - BUTTON_WIDTH / 2;
        firstRowY = Math.max(30, this.height / 2 - 105);

        Button header = Button.builder(
                Component.literal("✦  HOLD TO SPRINT SETTINGS  ✦").withStyle(ChatFormatting.GOLD),
                button -> { })
                .pos(buttonX, firstRowY - 26).size(BUTTON_WIDTH, 20).build();
        header.active = false;
        addRenderableWidget(header);

        toggle(buttonX, firstRowY, "Hold to sprint", () -> Config.enabled,
                () -> Config.enabled = !Config.enabled);
        addRenderableWidget(new DelaySlider(buttonX, firstRowY + ROW_HEIGHT));
        toggle(buttonX, firstRowY + ROW_HEIGHT * 2, "Restart timer after wall", () -> Config.resetOnWall,
                () -> Config.resetOnWall = !Config.resetOnWall);
        toggle(buttonX, firstRowY + ROW_HEIGHT * 3, "Restart after sneak/item", () -> Config.resetOnStop,
                () -> Config.resetOnStop = !Config.resetOnStop);
        toggle(buttonX, firstRowY + ROW_HEIGHT * 4, "Sprint-swim", () -> Config.swim,
                () -> Config.swim = !Config.swim);
        toggle(buttonX, firstRowY + ROW_HEIGHT * 5, "Auto run", () -> Config.keepRunning,
                () -> Config.keepRunning = !Config.keepRunning);

        addRenderableWidget(Button.builder(Component.literal("Reset to defaults"), button -> {
            Config.enabled = true;
            Config.delay = 3.0;
            Config.resetOnWall = false;
            Config.resetOnStop = false;
            Config.swim = true;
            Config.keepRunning = false;
            Config.save();
            Minecraft.getInstance().setScreenAndShow(new SettingsScreen(parent));
        }).pos(buttonX, firstRowY + ROW_HEIGHT * 6 + 2).size(BUTTON_WIDTH, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .pos(buttonX, firstRowY + ROW_HEIGHT * 7 + 2).size(BUTTON_WIDTH, 20).build());

        Button footer = Button.builder(
                Component.literal("Press any directional key (W, A, S, D) to stop auto run")
                        .withStyle(ChatFormatting.GRAY),
                button -> { })
                .pos(buttonX, firstRowY + ROW_HEIGHT * 8 + 4).size(BUTTON_WIDTH, 20).build();
        footer.active = false;
        addRenderableWidget(footer);
    }

    private void toggle(int x, int y, String name, BooleanSupplier state, Runnable flip) {
        addRenderableWidget(Button.builder(toggleLabel(name, state.getAsBoolean()), button -> {
            flip.run();
            button.setMessage(toggleLabel(name, state.getAsBoolean()));
            Config.save();
        }).pos(x, y).size(BUTTON_WIDTH, 20).build());
    }

    private static Component toggleLabel(String name, boolean on) {
        Component state = Component.literal(on ? "ON" : "OFF")
                .withStyle(on ? ChatFormatting.YELLOW : ChatFormatting.DARK_GRAY);
        return Component.literal(name + ": ").withStyle(ChatFormatting.WHITE).append(state);
    }

    @Override
    public void onClose() {
        Config.save();
        Minecraft.getInstance().setScreenAndShow(parent);
    }

    @Override
    public void removed() {
        Config.save();
    }

    private static final class DelaySlider extends AbstractSliderButton {
        DelaySlider(int x, int y) {
            super(x, y, BUTTON_WIDTH, 20, Component.literal(""), Config.delay / 10.0);
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            Component value = Component.literal(Config.delay + " seconds").withStyle(ChatFormatting.YELLOW);
            setMessage(Component.literal("Sprint delay: ").withStyle(ChatFormatting.WHITE).append(value));
        }

        @Override
        protected void applyValue() {
            Config.delay = Math.round(this.value * 20.0) / 2.0;
        }
    }
}
