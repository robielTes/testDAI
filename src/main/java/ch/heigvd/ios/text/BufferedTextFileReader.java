package ch.heigvd.ios.text;

import ch.heigvd.ios.Readable;

import java.io.*;
import java.nio.charset.StandardCharsets;


public class BufferedTextFileReader implements Readable {

    /**
     * Reads a file in text mode using UTF-8 encoding.
     * This method use the optimizations provided by buffered reading.
     *
     * @param filename the path to the file to read
     * @return the content of the file as a String
     */
    @Override
    public String read(String filename) {

        String result = "";

        try (Reader reader = new java.io.FileReader(filename, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(reader);) {

            int c;
            while ((c = br.read()) != -1) {
                result += (char) c;
            }
            br.close();

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage() +
                    ". Please verify the file name and path, or create the file if it does not exist.");
        }

    return result;

    }
}
