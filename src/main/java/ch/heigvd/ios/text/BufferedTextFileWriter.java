package ch.heigvd.ios.text;

import ch.heigvd.ios.Writable;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * A class that writes text files. This implementation writes the file using a buffered writer
 * around a file writer. It manages the writer and the buffered writer properly with a
 * try-with-resources block.
 */
public class BufferedTextFileWriter implements Writable {

    private static final String DEFAULT_FILENAME = "output.txt";

    @Override
    public void write(String filename, String data) throws IOException {

        if (filename == null || filename.isBlank()) {
            filename = DEFAULT_FILENAME;
        }

        if (data == null) {
            throw new IllegalArgumentException("Data must not be null");
        }

        try (Writer writer = new FileWriter(filename, StandardCharsets.UTF_8);
             BufferedWriter bw = new BufferedWriter(writer)){
            bw.write(data);
        } catch (IOException e) {
            throw new IOException("Failed to write file: " + filename, e);
        }

    }
}

