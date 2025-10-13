package ch.heigvd.ios;

import java.io.FileNotFoundException;
import java.io.IOException;

public interface Writable {
  void write(String filename, String data) throws IOException;
}
