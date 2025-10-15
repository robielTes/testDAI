package ch.heigvd.ios;

import java.io.IOException;

/**
 * Interface representing a readable data.
 */
public interface Readable {
  String read(String filename) throws IOException;
}
