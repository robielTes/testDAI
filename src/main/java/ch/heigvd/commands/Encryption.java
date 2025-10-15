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

// Encryption command class for handling encryption requests
@CommandLine.Command(name = "encrypt", description = "Encryption the input file using the secret word.")
public class Encryption implements Callable<Integer> {

    @CommandLine.ParentCommand protected Root parent; // Reference to the parent command

    @CommandLine.Spec
    private CommandLine.Model.CommandSpec spec; // Command specification for validation

    // Parameter for the secret word used in encryption
    @CommandLine.Parameters(
            index = "0",
            paramLabel = "SECRET",
            description = "Secret word used for encryption."
    )
    private String secret; // store the secret word

    // Command execution for encrypting the input file and writing to the output file
    @Override
    public Integer call() throws IOException {

        parent.validateInputs(spec); // Validate input and output files

        // Select appropriate reader and writer based on implementation type
        Readable reader = switch (parent.getImplementation()) {
            case TEXT -> new TextFileReader();
            case BUFFERED_TEXT -> new BufferedTextFileReader();
        };
        Writable writer = switch (parent.getImplementation()) {
            case TEXT -> new TextFileWriter();
            case BUFFERED_TEXT -> new BufferedTextFileWriter();
        };

        String data = reader.read(parent.getInput()); // Read data from input file
        String encrypted = Crypt.Crypt(data, secret, true); // Encrypt the data
        writer.write(parent.getOutput(), encrypted); // Write encrypted data to output file
        return 0; // Return success status
    }
}
