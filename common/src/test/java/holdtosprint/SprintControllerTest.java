package holdtosprint;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SprintControllerTest {
    @Test
    void delayCountsTicksBeforeStartingSprint() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertTrue(controller.tick(input(true, 2).build()));
    }

    @Test
    void releasingForwardResetsTheDelay() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(false, 2).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertTrue(controller.tick(input(true, 2).build()));
    }

    @Test
    void autoRunContinuesUntilANewDirectionalKeyIsPressed() {
        SprintController controller = new SprintController();
        assertTrue(controller.tick(input(true, 0).keepRunning(true).build()));
        assertTrue(controller.tick(input(false, 0).keepRunning(true).build()));
        assertFalse(controller.tick(input(false, 0).left(true).keepRunning(true).build()));
    }

    @Test
    void resetOnStopDeterminesWhetherInterruptionClearsTheDelay() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).sneaking(true).build()));
        assertTrue(controller.tick(input(true, 2).build()));

        controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).sneaking(true).resetOnStop(true).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertTrue(controller.tick(input(true, 2).build()));
    }

    @Test
    void hungerAndWaterRestrictionsDoNotResetTheTimer() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 1).foodLevel(6).build()));
        assertTrue(controller.tick(input(true, 1).build()));

        controller = new SprintController();
        assertFalse(controller.tick(input(true, 1).water(true, false, true).build()));
        assertTrue(controller.tick(input(true, 1).build()));
    }

    @Test
    void wallCollisionResetsTheDelayOnlyWhenConfigured() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).wall(true).build()));
        assertTrue(controller.tick(input(true, 2).build()));

        controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).wall(true).resetOnWall(true).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertTrue(controller.tick(input(true, 2).build()));
    }

    @Test
    void swimmingRequiresTheSwimSettingAndUnderwaterState() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 0).water(true, false, true).build()));
        assertFalse(controller.tick(input(true, 0).water(true, true, false).build()));
        assertTrue(controller.tick(input(true, 0).water(true, true, true).build()));
    }

    @Test
    void alreadySprintingPlayerDoesNotReceiveAnotherSprintRequest() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 0).sprinting(true).build()));
    }

    @Test
    void mayflyBypassesTheFoodThreshold() {
        SprintController controller = new SprintController();
        assertTrue(controller.tick(input(true, 0).foodLevel(0).mayfly(true).build()));
    }

    @Test
    void activeAutoRunRetainsItsExistingOverrideBehavior() {
        SprintController controller = new SprintController();
        assertTrue(controller.tick(input(true, 0).keepRunning(true).build()));
        assertTrue(controller.tick(input(false, 0).keepRunning(true)
                .sneaking(true).usingItem(true).foodLevel(0)
                .water(true, false, false).build()));
    }

    @Test
    void disablingOrLosingThePlayerClearsTheController() {
        SprintController controller = new SprintController();
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(input(true, 2).enabled(false).build()));
        assertFalse(controller.tick(input(true, 2).build()));
        assertFalse(controller.tick(SprintController.Input.noPlayer()));
        assertFalse(controller.tick(input(true, 2).build()));
    }

    private static Builder input(boolean up, long delayTicks) {
        return new Builder(up, delayTicks);
    }

    private static final class Builder {
        private final boolean up;
        private final long delayTicks;
        private boolean enabled = true;
        private boolean left;
        private boolean sneaking;
        private boolean usingItem;
        private boolean resetOnStop;
        private int foodLevel = 20;
        private boolean mayfly;
        private boolean inWater;
        private boolean swim = true;
        private boolean underWater;
        private boolean keepRunning;
        private boolean wall;
        private boolean resetOnWall;
        private boolean sprinting;

        private Builder(boolean up, long delayTicks) {
            this.up = up;
            this.delayTicks = delayTicks;
        }

        Builder enabled(boolean value) { enabled = value; return this; }
        Builder left(boolean value) { left = value; return this; }
        Builder sneaking(boolean value) { sneaking = value; return this; }
        Builder usingItem(boolean value) { usingItem = value; return this; }
        Builder resetOnStop(boolean value) { resetOnStop = value; return this; }
        Builder foodLevel(int value) { foodLevel = value; return this; }
        Builder mayfly(boolean value) { mayfly = value; return this; }
        Builder water(boolean inWater, boolean swim, boolean underWater) {
            this.inWater = inWater;
            this.swim = swim;
            this.underWater = underWater;
            return this;
        }
        Builder keepRunning(boolean value) { keepRunning = value; return this; }
        Builder wall(boolean value) { wall = value; return this; }
        Builder resetOnWall(boolean value) { resetOnWall = value; return this; }
        Builder sprinting(boolean value) { sprinting = value; return this; }

        SprintController.Input build() {
            return new SprintController.Input(true, enabled, up, false, left, false,
                    sneaking, usingItem, wall, resetOnStop, resetOnWall, delayTicks,
                    foodLevel, mayfly, inWater, swim, underWater, sprinting, keepRunning);
        }
    }
}
