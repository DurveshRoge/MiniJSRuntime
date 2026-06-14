package builtin;

/**
 * Represents custom runtime bindings injected into the JS environment.
 * Allows JavaScript code to query the execution engine natively.
 */
public class ConsoleSupport {

    public String version() {
        return "MiniJSRuntime v1.0.0 (Powered by GraalJS)";
    }

    public void info() {
        System.out.println("Runtime: MiniJSRuntime");
        System.out.println("Engine: GraalVM ECMAScript 2022");
        System.out.println("Platform: Java Polyglot Environment");
    }
}