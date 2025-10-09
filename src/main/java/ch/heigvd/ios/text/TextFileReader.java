package ch.heigvd.ios.text;

import ch.heigvd.ios.Readable;

import java.io.*;
import java.nio.charset.StandardCharsets;


public class TextFileReader implements Readable {

  @Override
  public String read(String filename) {

      String result = "";

      try (Reader reader = new java.io.FileReader(filename, StandardCharsets.UTF_8);) {
          int c;
          while ((c = reader.read()) != -1) {
              result += (char) c;
          }
      } catch (IOException e) {
          System.out.println("Exception: " + e);
      }

      return result;
  }
}
