package runtime;

import org.graalvm.polyglot.PolyglotException;
import util.Logger;

/**
 * Centralized exception handler for JavaScript execution errors.
 */
public class RuntimeExceptionHandler {

    public void handle(PolyglotException e) {
        if (e.isSyntaxError()) {
            Logger.error("Syntax Error: " + e.getMessage());
        } else if (e.isGuestException()) {
            Logger.error("Runtime Exception: " + e.getMessage());
        } else if (e.isCancelled() || e.isInterrupted()) {
            Logger.warning("Execution interrupted.");
        } else {
            Logger.error("Internal Engine Error: " + e.getMessage());
        }

        if (e.getSourceLocation() != null) {
            Logger.error("at line " + e.getSourceLocation().getStartLine() +
                    ", column " + e.getSourceLocation().getStartColumn());
        }
    }

    public void handle(Exception e) {
        Logger.error(e.getMessage());
    }
}