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

// Decryption command class for handling decryption requests
@CommandLine.Command(name = "decrypt", description = "Decrypt the input file using the secret word.")
public class Decryption implements Callable<Integer> {

    @CommandLine.ParentCommand
    protected Root parent; // Reference to the parent command


    @CommandLine.Spec
    private CommandLine.Model.CommandSpec spec; // Command specification for validation

    // Parameter for the secret word used in decryption
    @CommandLine.Parameters(
            index = "0",
            paramLabel = "SECRET",
            description = "Secret word used for decryption."
    )
    private String secret; // store the secret word

    // Command execution for decrypting the input file and writing to the output file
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
        String decrypted = Crypt.Crypt(data, secret, false); // Decrypt the data
        writer.write(parent.getOutput(), decrypted); // Write decrypted data to output file
        return 0; // Return success status
    }
}

