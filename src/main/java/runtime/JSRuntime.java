package runtime;

import builtin.ConsoleSupport;
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.PolyglotException;
import org.graalvm.polyglot.Source;
import org.graalvm.polyglot.Value;
import util.Logger;

import java.io.IOException;
import java.util.Scanner;

/**
 * Core execution engine managing the GraalJS Context.
 */
public class JSRuntime {

    private final FileLoader fileLoader;
    private final RuntimeExceptionHandler exceptionHandler;

    public JSRuntime() {
        this.fileLoader = new FileLoader();
        this.exceptionHandler = new RuntimeExceptionHandler();
    }

    /**
     * Initializes a fresh GraalVM JS context with required languages.
     */
    private Context createContext() {
        // Explicitly allow both 'js' and 'regex'
        return Context.newBuilder("js", "regex")
                .option("js.ecmascript-version", "2022")
                .out(System.out)
                .err(System.err)
                .allowAllAccess(true) // Required for full polyglot integration
                .build();
    }

    /**
     * Executes a given JS file with performance statistics.
     */
    public void executeFile(String filePath) {
        try (Context context = createContext()) {
            // Inject Custom Innovation: `runtime` bindings after context is ready
            context.getBindings("js").putMember("runtime", new ConsoleSupport());

            String code = fileLoader.loadFile(filePath);
            Source source = Source.newBuilder("js", code, filePath).build();

            long startTime = System.currentTimeMillis();

            context.eval(source);

            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            printStats(duration, code.split("\n").length);

        } catch (IOException e) {
            exceptionHandler.handle(e);
        } catch (PolyglotException e) {
            exceptionHandler.handle(e);
        }
    }

    /**
     * Starts an interactive REPL mode.
     */
    public void startRepl() {
        try (Context context = createContext(); Scanner scanner = new Scanner(System.in)) {
            // Inject Custom Innovation
            context.getBindings("js").putMember("runtime", new ConsoleSupport());

            Logger.success("MiniJSRuntime REPL Session Started. Type 'exit' to quit.");
            while (true) {
                Logger.print(">> ");
                String input = scanner.nextLine();
                if (input.trim().equalsIgnoreCase("exit")) break;
                if (input.trim().isEmpty()) continue;

                try {
                    Value result = context.eval("js", input);
                    if (!result.isNull() && !result.isHostObject()) {
                        if (!"undefined".equals(result.toString())) {
                            System.out.println(result.toString());
                        }
                    }
                } catch (PolyglotException e) {
                    exceptionHandler.handle(e);
                }
            }
        }
        Logger.info("Goodbye!");
    }

    private void printStats(long durationMillis, int lineCount) {
        System.out.println("\n------------------------------------------------");
        Logger.success("Execution completed successfully.");
        System.out.println("Execution Time   : " + durationMillis + " ms");
        System.out.println("Lines Executed   : " + lineCount);
        System.out.println("Runtime Status   : 0 (OK)");
        System.out.println("------------------------------------------------");
    }
}