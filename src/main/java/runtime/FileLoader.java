package runtime;

import util.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Handles validation and loading of JavaScript files.
 */
public class FileLoader {

    /**
     * Reads a JS file and returns its content as a String.
     * @param filePath Path to the JavaScript file.
     * @return Content of the file.
     * @throws IOException If the file does not exist or cannot be read.
     */
    public String loadFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            throw new IOException("File not found: " + filePath);
        }
        if (!Files.isReadable(path)) {
            throw new IOException("File is not readable: " + filePath);
        }
        return Files.readString(path);
    }
}