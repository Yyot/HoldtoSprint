package holdtosprint;

/** Shared, loader-independent sprint timing and auto-run state machine. */
public final class SprintController {
    private int heldTicks;
    private boolean keepRunningActive;
    private boolean previousUp, previousDown, previousLeft, previousRight;

    /** Returns true when the loader adapter should call player.setSprinting(true). */
    public boolean tick(Input input) {
        if (!input.playerPresent()) {
            heldTicks = 0;
            keepRunningActive = false;
            return false;
        }

        boolean directionalPressed = (input.up() && !previousUp)
                || (input.down() && !previousDown)
                || (input.left() && !previousLeft)
                || (input.right() && !previousRight);
        previousUp = input.up();
        previousDown = input.down();
        previousLeft = input.left();
        previousRight = input.right();

        if (!input.enabled()) {
            heldTicks = 0;
            keepRunningActive = false;
            return false;
        }

        // Keep the existing auto-run override semantics unchanged.
        if (keepRunningActive) {
            if (!input.keepRunning() || directionalPressed) {
                keepRunningActive = false;
                heldTicks = 0;
                return false;
            }
            return true;
        }

        if (!input.up()) {
            heldTicks = 0;
            return false;
        }

        boolean interrupted = input.sneaking() || input.usingItem();
        if ((interrupted && input.resetOnStop())
                || (input.horizontalCollision() && input.resetOnWall())) {
            heldTicks = 0;
            return false;
        }

        if (heldTicks < input.delayTicks()) {
            heldTicks++;
            return false;
        }

        boolean hasFood = input.foodLevel() > 6 || input.mayfly();
        boolean waterOk = !input.inWater() || (input.swim() && input.underWater());
        if (hasFood && waterOk && !interrupted && !input.sprinting()
                && !input.horizontalCollision()) {
            if (input.keepRunning()) keepRunningActive = true;
            return true;
        }
        return false;
    }

    public void cancelAutoRun() {
        keepRunningActive = false;
    }

    public record Input(boolean playerPresent, boolean enabled,
            boolean up, boolean down, boolean left, boolean right,
            boolean sneaking, boolean usingItem, boolean horizontalCollision,
            boolean resetOnStop, boolean resetOnWall, long delayTicks,
            int foodLevel, boolean mayfly, boolean inWater, boolean swim,
            boolean underWater, boolean sprinting, boolean keepRunning) {
        public static Input noPlayer() {
            return new Input(false, false, false, false, false, false,
                    false, false, false, false, false, 0L, 0, false,
                    false, false, false, false, false);
        }
    }
}
