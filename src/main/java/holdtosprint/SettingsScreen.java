package holdtosprint;

import java.util.function.BooleanSupplier;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class SettingsScreen extends Screen {
    private static final int PANEL_WIDTH = 286;
    private static final int BUTTON_WIDTH = 250;
    private static final int ROW_HEIGHT = 24;

    private int panelTop;
    private int buttonX;
    private int firstRowY;

    SettingsScreen() {
        super(Component.literal("Hold to Sprint"));
    }

    @Override
    protected void init() {
        buttonX = this.width / 2 - BUTTON_WIDTH / 2;
        firstRowY = Math.max(30, this.height / 2 - 105);
        panelTop = firstRowY - 30;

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
            HoldToSprint.client.setScreenAndShow(new SettingsScreen());
        }).pos(buttonX, firstRowY + ROW_HEIGHT * 6 + 2).size(BUTTON_WIDTH, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .pos(buttonX, firstRowY + ROW_HEIGHT * 7 + 2).size(BUTTON_WIDTH, 20).build());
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
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(graphics, mouseX, mouseY, partialTick);

        int panelLeft = this.width / 2 - PANEL_WIDTH / 2;
        int panelBottom = firstRowY + ROW_HEIGHT * 8 + 30;
        graphics.fill(panelLeft, panelTop, panelLeft + PANEL_WIDTH, panelBottom, 0xD9101724);
        graphics.fill(panelLeft, panelTop, panelLeft + PANEL_WIDTH, panelTop + 2, 0xFFFFC928);
        graphics.fill(panelLeft, panelBottom - 2, panelLeft + PANEL_WIDTH, panelBottom, 0xFF39465A);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font,
                Component.literal("SPRINT SETTINGS").withStyle(ChatFormatting.GOLD),
                this.width / 2, panelTop + 10, 0xFFFFFF);
        graphics.drawCenteredString(this.font,
                Component.literal("Press any directional key (WASD) to stop auto run")
                        .withStyle(ChatFormatting.GRAY),
                this.width / 2, firstRowY + ROW_HEIGHT * 8 + 9, 0xFFFFFF);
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
