package ch.heigvd.ios.text;

import ch.heigvd.ios.Writable;

import java.io.*;
import java.nio.charset.StandardCharsets;


/**
 * A class that writes text files. This implementation write the file byte per byte. It manages the
 * file writer properly with a try-catch-finally block.
 */
public class TextFileWriter implements Writable {

  @Override
  public void write(String filename, String data) throws IOException {

      Writer writer = null;

      System.out.println("text");

      try {
          writer = new FileWriter(filename, StandardCharsets.UTF_8);

          writer.write(data);
      } catch (IOException e) {
          System.err.println("Error: " + e.getMessage());
      }finally {
          if (writer != null) {
              try {
                  writer.close();
              } catch (IOException e) {
                  System.out.println("Exception in close writer: " + e.getMessage());
              }
          }
      }
  }
}

