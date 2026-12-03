package carsharing.util;

import java.util.Locale;

/** Консольний журнал подій у форматі: [час] [джерело] подія. Час умовний (крок 5 с). */
public final class Log {
    private static int seconds = 9 * 3600; // умовний початок: 09:00:00

    private Log() {
    }

    public static void log(String source, String event) {
        seconds += 5;
        System.out.printf("[%02d:%02d:%02d] [%s] %s%n",
                seconds / 3600, (seconds / 60) % 60, seconds % 60, source, event);
    }

    public static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    public static String num(double value) {
        return String.format(Locale.ROOT, "%.1f", value);
    }
}
