package holdtosprint;

import java.util.function.BooleanSupplier;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class SettingsScreen extends Screen {
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_GAP = 6;
    private static final int HALF_BUTTON_WIDTH = (BUTTON_WIDTH - BUTTON_GAP) / 2;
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
        firstRowY = Math.max(30, this.height / 2 - 102);
        Button header = Button.builder(
                Component.literal("✦  HOLD TO SPRINT SETTINGS  ✦").withStyle(ChatFormatting.GOLD),
                button -> { })
                .pos(buttonX, firstRowY - 26).size(BUTTON_WIDTH, 20).build();
        header.active = false;
        addRenderableWidget(header);

        toggle(buttonX, firstRowY, "Hold to sprint", () -> Config.enabled,
                () -> Config.enabled = !Config.enabled);
        addRenderableWidget(new DelaySlider(buttonX, firstRowY + ROW_HEIGHT));
        // Compact options are arranged in two side-by-side pairs.
        toggle(buttonX, firstRowY + ROW_HEIGHT * 2, HALF_BUTTON_WIDTH, "Wall reset",
                () -> Config.resetOnWall, () -> Config.resetOnWall = !Config.resetOnWall);
        toggle(buttonX + HALF_BUTTON_WIDTH + BUTTON_GAP, firstRowY + ROW_HEIGHT * 2,
                HALF_BUTTON_WIDTH, "Sneak/item reset",
                () -> Config.resetOnStop, () -> Config.resetOnStop = !Config.resetOnStop);
        toggle(buttonX, firstRowY + ROW_HEIGHT * 3, HALF_BUTTON_WIDTH, "Sprint-swim",
                () -> Config.swim, () -> Config.swim = !Config.swim);
        toggle(buttonX + HALF_BUTTON_WIDTH + BUTTON_GAP, firstRowY + ROW_HEIGHT * 3,
                HALF_BUTTON_WIDTH, "Auto run",
                () -> Config.keepRunning, () -> Config.keepRunning = !Config.keepRunning);

        addRenderableWidget(Button.builder(Component.literal("Reset to defaults"), button -> {
            Config.enabled = true;
            Config.delay = 3.0;
            Config.resetOnWall = false;
            Config.resetOnStop = false;
            Config.swim = true;
            Config.keepRunning = false;
            Config.save();
            this.minecraft.setScreenAndShow(new SettingsScreen(parent));
        }).pos(buttonX, firstRowY + ROW_HEIGHT * 4 + 2).size(BUTTON_WIDTH, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .pos(buttonX, firstRowY + ROW_HEIGHT * 5 + 2).size(BUTTON_WIDTH, 20).build());

        Button footer = Button.builder(
                Component.literal("Press A, S, or D to stop auto run")
                        .withStyle(ChatFormatting.GRAY),
                button -> { })
                .pos(buttonX, firstRowY + ROW_HEIGHT * 6 + 4).size(BUTTON_WIDTH, 20).build();
        footer.active = false;
        addRenderableWidget(footer);
    }

    private void toggle(int x, int y, String name, BooleanSupplier state, Runnable flip) {
        toggle(x, y, BUTTON_WIDTH, name, state, flip);
    }

    private void toggle(int x, int y, int width, String name,
                        BooleanSupplier state, Runnable flip) {
        addRenderableWidget(Button.builder(toggleLabel(name, state.getAsBoolean()), button -> {
            flip.run();
            button.setMessage(toggleLabel(name, state.getAsBoolean()));
            Config.save();
        }).pos(x, y).size(width, 20).build());
    }

    private static Component toggleLabel(String name, boolean on) {
        Component state = Component.literal(on ? "ON" : "OFF")
                .withStyle(on ? ChatFormatting.GREEN : ChatFormatting.DARK_RED);
        return Component.literal(name + ": ").withStyle(ChatFormatting.WHITE).append(state);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        Component credit = Component.literal("Made by Yyot ©").withStyle(ChatFormatting.DARK_GRAY);
        graphics.text(this.font, credit, this.width - this.font.width(credit) - 6,
                this.height - 12, 0xFF505050, false);
    }

    @Override
    public void onClose() {
        Config.save();
        this.minecraft.setScreenAndShow(parent);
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
