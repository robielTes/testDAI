package ch.heigvd.commands;

import ch.heigvd.ios.Readable;
import ch.heigvd.ios.text.BufferedTextFileReader;
import ch.heigvd.ios.text.TextFileReader;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "encrypt", description = "Encryption the input file using the secret word.")
public class Decryption implements Callable<Integer> {
  @CommandLine.ParentCommand protected Root parent;

  @Override
  public Integer call() {
    Readable reader =
        switch (parent.getImplementation()) {
          case TEXT -> new TextFileReader();
          case BUFFERED_TEXT -> new BufferedTextFileReader();
        };

    System.out.println(
        "Reading from "
            + parent.getFilename()
            + " using "
            + parent.getImplementation()
            + " implementation.");

    reader.read(parent.getFilename());
    return 0;
  }
}
