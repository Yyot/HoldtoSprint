package holdtosprint;

import java.util.function.BooleanSupplier;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class SettingsScreen extends Screen {
    SettingsScreen() {
        super(Component.literal("Hold to Sprint Settings"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = Math.max(5, this.height / 2 - 96);

        toggle(x, y, "Hold to sprint", () -> Config.enabled, () -> Config.enabled = !Config.enabled);
        addRenderableWidget(new DelaySlider(x, y + 24));
        toggle(x, y + 48, "Restart timer after wall", () -> Config.resetOnWall, () -> Config.resetOnWall = !Config.resetOnWall);
        toggle(x, y + 72, "Restart after sneak/item", () -> Config.resetOnStop, () -> Config.resetOnStop = !Config.resetOnStop);
        toggle(x, y + 96, "Sprint-swim", () -> Config.swim, () -> Config.swim = !Config.swim);
        toggle(x, y + 120, "Keep running (press direction to stop)", () -> Config.keepRunning,
                () -> Config.keepRunning = !Config.keepRunning);

        addRenderableWidget(Button.builder(Component.literal("Reset to defaults"), button -> {
            Config.enabled = true;
            Config.delay = 3.0;
            Config.resetOnWall = false;
            Config.resetOnStop = false;
            Config.swim = true;
            Config.keepRunning = false;
            Config.save();
            HoldToSprint.client.setScreenAndShow(new SettingsScreen());
        }).pos(x, y + 144).size(200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .pos(x, y + 172).size(200, 20).build());
    }

    private void toggle(int x, int y, String label, BooleanSupplier state, Runnable flip) {
        addRenderableWidget(Button.builder(label(label, state.getAsBoolean()), button -> {
            flip.run();
            button.setMessage(label(label, state.getAsBoolean()));
            Config.save();
        }).pos(x, y).size(200, 20).build());
    }

    private static Component label(String name, boolean on) {
        return Component.literal(name + ": " + (on ? "ON" : "OFF"));
    }

    @Override
    public void removed() {
        Config.save();
    }

    private static final class DelaySlider extends AbstractSliderButton {
        DelaySlider(int x, int y) {
            super(x, y, 200, 20, Component.literal(""), Config.delay / 10.0);
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.literal("Delay: " + Config.delay + " seconds"));
        }

        @Override
        protected void applyValue() {
            Config.delay = Math.round(this.value * 20.0) / 2.0;
        }
    }
}
