package util;

/**
 * Utility class for standardized console logging.
 */
public class Logger {
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_CYAN = "\u001B[36m";

    public static void info(String message) {
        System.out.println(ANSI_CYAN + "[INFO] " + ANSI_RESET + message);
    }

    public static void success(String message) {
        System.out.println(ANSI_GREEN + "[SUCCESS] " + ANSI_RESET + message);
    }

    public static void warning(String message) {
        System.out.println(ANSI_YELLOW + "[WARNING] " + ANSI_RESET + message);
    }

    public static void error(String message) {
        System.err.println(ANSI_RED + "[ERROR] " + ANSI_RESET + message);
    }

    public static void print(String message) {
        System.out.print(message);
    }
}