# MiniJSRuntime 🚀

A high-performance, lightweight **Polyglot JavaScript Runtime** engine built on the JVM. Designed to bridge high-level JavaScript logic with the robust performance of the GraalVM ecosystem.

## 🏗️ Architecture & Design

The runtime follows a modular design, ensuring clean separation between CLI input, file IO, and the execution engine.

* **Engine Core:** Built using **GraalVM/Truffle**, enabling high-performance execution of ES2022 JavaScript code.
* **OOP Design:** Strict adherence to separation of concerns via `FileLoader`, `JSRuntime`, and `RuntimeExceptionHandler`.
* **Polyglot Bindings:** Exposes a native Java object to the JS context, allowing for cross-language interoperability (see `runtime.info()` demo).

## 🚀 Key Innovations

1. **Interactive REPL:** Built-in read-eval-print loop for real-time JavaScript experimentation.
2. **Execution Telemetry:** Automatic tracking of execution time and lines-of-code metrics per run.
3. **Native Runtime Bindings:** A custom `ConsoleSupport` API injected directly into the JS environment, providing native feedback.

## 🛠️ Supported JavaScript Features

* **Modern Syntax:** ES6+ (Arrow functions, spread/rest operators, template literals).
* **Array/String Mastery:** Full support for `map`, `filter`, `reduce`, `splice`, and Regex pattern matching.
* **Built-in Objects:** `Math`, `Date`, and advanced `JSON` manipulation.

## 📋 Getting Started

### Prerequisites

* JDK 17 or higher.
* Apache Maven 3.x.

### Build

```bash
mvn clean package

```

### Run (Official Execution Command)

For the most robust execution (avoiding classpath issues), use the direct classpath method:

```bash
java -cp "target/classes;[PATH_TO_M2_REPO]/graal-sdk-22.3.2.jar;[PATH_TO_M2_REPO]/js-22.3.2.jar;[PATH_TO_M2_REPO]/regex-22.3.2.jar;[PATH_TO_M2_REPO]/truffle-api-22.3.2.jar;[PATH_TO_M2_REPO]/icu4j-71.1.jar" Main [path_to_js_file]

```

*Note: Replace `[PATH_TO_M2_REPO]` with the location of your local `.m2/repository/org/graalvm/...` files.*

## 🧪 Verification

Your runtime has been stress-tested against:

* **TC-1 to TC-5:** Mandatory pattern, math, array, and logic challenges.
* **Advanced Features:** Date handling, functional programming, and closure scopes.
* **Edge Cases:** Regex-based string operations and stack/heap memory management.

---

*Built with passion for Thunder Hackathon 2.0 ⚡*



