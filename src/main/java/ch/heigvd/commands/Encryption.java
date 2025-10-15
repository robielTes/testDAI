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

@CommandLine.Command(name = "encrypt", description = "Encryption the input file using the secret word.")
public class Encryption implements Callable<Integer> {

    @CommandLine.ParentCommand protected Root parent;

    @CommandLine.Spec
    private CommandLine.Model.CommandSpec spec;

    @CommandLine.Parameters(
            index = "0",
            paramLabel = "SECRET",
            description = "Secret word used for encryption."
    )
    private String secret;

    @Override
    public Integer call() throws IOException {

        parent.validateInputs(spec);

        Readable reader = switch (parent.getImplementation()) {
            case TEXT -> new TextFileReader();
            case BUFFERED_TEXT -> new BufferedTextFileReader();
        };
        Writable writer = switch (parent.getImplementation()) {
            case TEXT -> new TextFileWriter();
            case BUFFERED_TEXT -> new BufferedTextFileWriter();
        };

        String data = reader.read(parent.getInput());
        String encrypted = Crypt.Crypt(data, secret, true);
        writer.write(parent.getOutput(), encrypted);
        return 0;
    }
}
