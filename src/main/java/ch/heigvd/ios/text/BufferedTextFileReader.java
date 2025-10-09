package ch.heigvd.ios.text;

import ch.heigvd.ios.Readable;

import java.io.*;
import java.nio.charset.StandardCharsets;


public class BufferedTextFileReader implements Readable {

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
            System.out.println("Exception: " + e);
        }

    return result;

    }
}
