package ch.heigvd.ios.text;

import ch.heigvd.ios.Readable;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * A class that read text files using a buffered reader.
 * This implementation manages the file writer properly with a try with ressources.
 */
public class BufferedTextFileReader implements Readable {

    /**
     * Reads a file in text mode using UTF-8 encoding.
     * This method use the optimizations provided by buffered reading.
     *
     * @param filename the path to the file to read
     * @throws IOException If an I/O error occurs during writing.
     * @return the content of the file as a String
     */
    @Override
    public String read(String filename) throws IOException {

        String result = "";

        try (Reader reader = new java.io.FileReader(filename, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(reader);) {

            int c;
            while ((c = br.read()) != -1) {
                result += (char) c;
            }
            br.close();

        } catch (IOException e) {
            // Rethrow IOException with a custom message
            throw new IOException("Failed to write file: " + filename
                    + ". Please verify the file name and path, or create the file if it does not exist.", e);
        }

    return result;

    }
}
