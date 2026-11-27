package co.edu.udea.calidad.digitalbank.utils;

/** Pause between steps to follow the test during the presentation. Set it with -Dstep.pause=ms (0 disables it). */
public final class Wait {

    private static final int DEFAULT_PAUSE_MS = 1000;

    private Wait() {
    }

    public static void aLittleBitTime() {
        aLittleBitTime(Integer.getInteger("step.pause", DEFAULT_PAUSE_MS));
    }

    public static void aLittleBitTime(int milliseconds) {
        if (milliseconds <= 0) {
            return;
        }
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
