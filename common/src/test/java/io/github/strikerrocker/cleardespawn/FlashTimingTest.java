package io.github.strikerrocker.cleardespawn;

public final class FlashTimingTest {
    public static void main(String[] args) {
        for (int seconds = 0; seconds <= 300; seconds++) {
            for (int ticks = 0; ticks <= 6200; ticks++) {
                for (boolean urgent : new boolean[] { false, true }) {
                    boolean expected = false;
                    if (ticks <= 20 * seconds) {
                        if (urgent) {
                            int factor = Math.max(2, ticks / 20);
                            expected = ticks % factor < 0.5f * factor;
                        } else {
                            expected = ticks % 20 < 10;
                        }
                    }
                    if (FlashTiming.isHidden(ticks, seconds, urgent) != expected) {
                        throw new AssertionError("Mismatch at " + ticks + ", " + seconds + ", " + urgent);
                    }
                }
            }
        }
        System.out.println("Flash timing matches upstream for all tested values.");
    }
}
