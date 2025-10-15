package ch.heigvd.ios.text;

import ch.heigvd.ios.Readable;

import java.io.*;
import java.nio.charset.StandardCharsets;


public class TextFileReader implements Readable {

    /**
     * Reads a file in text mode using UTF-8 encoding.
     * This method does not use the optimizations provided by buffered reading,
     * and may therefore be slower for large files.
     *
     * @param filename the path to the file to read
     * @return the content of the file as a String
     */
  @Override
  public String read(String filename) {

      String result = "";

      try (Reader reader = new java.io.FileReader(filename, StandardCharsets.UTF_8);) {

          int c;
          while ((c = reader.read()) != -1) {
              result += (char) c;
          }

      } catch (IOException e) {
          System.err.println("Error: " + e.getMessage() +
                  ". Please verify the file name and path, or create the file if it does not exist.");
      }

      return result;
  }
}
