package ch.heigvd.commands;

import ch.heigvd.ios.Writable;
import ch.heigvd.ios.text.BufferedTextFileWriter;
import ch.heigvd.ios.text.TextFileWriter;
import java.util.concurrent.Callable;
import picocli.CommandLine;

@CommandLine.Command(name = "write", description = "Write to a file.")
public class Write implements Callable<Integer> {
  @CommandLine.ParentCommand protected Root parent;

  @CommandLine.Option(
      names = {"-s", "--size"},
      description = "Size in bytes",
      required = true)
  protected int sizeInBytes;

  @Override
  public Integer call() {
    Writable writer =
        switch (parent.getImplementation()) {
          case TEXT -> new TextFileWriter();
          case BUFFERED_TEXT -> new BufferedTextFileWriter();
        };

    System.out.println(
        "Writing to "
            + parent.getFilename()
            + " using "
            + parent.getImplementation()
            + " implementation.");

    writer.write(parent.getFilename(), sizeInBytes);
    return 0;
  }
}
