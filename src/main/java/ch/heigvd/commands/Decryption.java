package ch.heigvd.commands;

import ch.heigvd.ios.Readable;
import ch.heigvd.ios.Writable;
import ch.heigvd.ios.text.BufferedTextFileReader;
import ch.heigvd.ios.text.BufferedTextFileWriter;
import ch.heigvd.ios.text.TextFileReader;
import ch.heigvd.ios.text.TextFileWriter;

import java.io.IOException;
import java.util.concurrent.Callable;

import ch.heigvd.service.Crypt;
import picocli.CommandLine;

@CommandLine.Command(name = "decrypt", description = "Decrypt the input file using the secret word.")
public class Decryption implements Callable<Integer> {
  @CommandLine.ParentCommand protected Root parent;

    @CommandLine.Spec
    private CommandLine.Model.CommandSpec spec;

    @CommandLine.Parameters(
            index = "0",
            paramLabel = "SECRET",
            description = "Secret word used for decryption."
    )

    private String secret;

  @Override
  public Integer call() throws IOException {

      // Ensure -i exists, -o defaults to 'output.txt'
      parent.validateInputs(spec);

      Readable reader = switch (parent.getImplementation()) {
          case TEXT -> new TextFileReader();
          case BUFFERED_TEXT -> new BufferedTextFileReader();
      };
      Writable writer = switch (parent.getImplementation()) {
          case TEXT -> new TextFileWriter();
          case BUFFERED_TEXT -> new BufferedTextFileWriter();
      };

      System.out.printf(
              "Decrypting '%s' -> '%s' using %s (secret='%s')%n",
              parent.getInput(), parent.getOutput(), parent.getImplementation(), secret
      );

      String data = reader.read(parent.getInput());
      String decrypted = Crypt.Crypt(data, secret, false);
      writer.write(parent.getOutput(), decrypted);
    return 0;
  }
}

