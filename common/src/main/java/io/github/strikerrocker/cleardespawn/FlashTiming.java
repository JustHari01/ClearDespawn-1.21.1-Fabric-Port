package io.github.strikerrocker.cleardespawn;

/** Determines whether a dropped item is hidden for the current render tick. */
public final class FlashTiming {
    private FlashTiming() {}

    public static boolean isHidden(int remainingTicks, int flashStartSeconds, boolean urgent) {
        if (remainingTicks > 20 * flashStartSeconds) {
            return false;
        }
        if (urgent) {
            int flashFactor = Math.max(2, remainingTicks / 20);
            return remainingTicks % flashFactor < 0.5f * flashFactor;
        }
        return remainingTicks % 20 < 10;
    }
}
