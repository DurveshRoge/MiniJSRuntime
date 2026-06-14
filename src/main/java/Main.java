import runtime.JSRuntime;
import util.Logger;

/**
 * Main entry point for the MiniJSRuntime application.
 */
public class Main {
    public static void main(String[] args) {
        JSRuntime runtime = new JSRuntime();

        if (args.length == 0) {
            Logger.info("No input file provided. Starting MiniJSRuntime Interactive REPL...");
            runtime.startRepl();
        } else {
            String filePath = args[0];
            runtime.executeFile(filePath);
        }
    }
}