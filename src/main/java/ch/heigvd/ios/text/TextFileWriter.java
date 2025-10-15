package ch.heigvd.ios.text;

import ch.heigvd.ios.Writable;

import java.io.*;
import java.nio.charset.StandardCharsets;


/**
 * A simple implementation of Writable that writes text data to a file.
 */
public class TextFileWriter implements Writable {

    private static final String DEFAULT_FILENAME = "output.txt"; // Default output file name

    // This method writes data to a file with the specified filename.
    // @param filename The name of the file to write to.
    // @param data The data to write to the file.
    // @throws IOException If an I/O error occurs during writing.
    @Override
    public void write(String filename, String data) throws IOException {

        if (filename == null || filename.isBlank()) { // Check if filename is null or blank
            filename = DEFAULT_FILENAME;
        }

        if (data == null) { // Check if data is null
            throw new IllegalArgumentException("Data must not be null");
        }

        // Use try-with-resources to ensure the writer is closed properly
        try (Writer writer = new FileWriter(filename, StandardCharsets.UTF_8)) {
            writer.write(data);
        } catch (IOException e) {
            throw new IOException("Failed to write file: " + filename, e); // Rethrow IOException with a custom message
        }
    }
}

