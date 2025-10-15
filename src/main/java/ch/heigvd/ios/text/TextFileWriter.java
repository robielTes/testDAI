package ch.heigvd.ios.text;

import ch.heigvd.ios.Writable;

import java.io.*;
import java.nio.charset.StandardCharsets;


/**
 * A class that writes text files. This implementation write the file byte per byte. It manages the
 * file writer properly with a try-catch-finally block.
 */
public class TextFileWriter implements Writable {

    private static final String DEFAULT_FILENAME = "output.txt";

    @Override
    public void write(String filename, String data) throws IOException {

        if (filename == null || filename.isBlank()) {
            filename = DEFAULT_FILENAME;
        }

        if (data == null) {
            throw new IllegalArgumentException("Data must not be null");
        }

        try (Writer writer = new FileWriter(filename, StandardCharsets.UTF_8)) {
            writer.write(data);
        } catch (IOException e) {
            throw new IOException("Failed to write file: " + filename, e);
        }
    }
}

