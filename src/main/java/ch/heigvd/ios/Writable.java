package ch.heigvd.ios;

import java.io.IOException;

/**
 * Interface representing a writable data.
 */
public interface Writable {
    void write(String filename, String data) throws IOException; // Method to write data to a specified file
}
