package ch.heigvd.commands;

import ch.heigvd.ios.Writable;
import ch.heigvd.ios.text.BufferedTextFileReader;
import ch.heigvd.ios.text.BufferedTextFileWriter;
import ch.heigvd.ios.text.TextFileReader;
import ch.heigvd.ios.text.TextFileWriter;
import picocli.CommandLine;

import java.io.File;

// Root command, holds common options and subcommands
@CommandLine.Command(
        description = "A small CLI project that encrypt & decrypt file Java IOs.",
        version = "1.0.0",
        subcommands = {
                ch.heigvd.commands.Encryption.class, // Subcommand for encryption
                ch.heigvd.commands.Decryption.class  // Subcommand for decryption
        },
        scope = CommandLine.ScopeType.INHERIT, // Inherit options to subcommands
        mixinStandardHelpOptions = true // Add standard help options (-h, --help, -V, --version
)
// Root command class holds common options and subcommands using picocli for command-line parsing
public class Root {
    // Enum for available I/O implementations    
    public enum AvailableInputOutputImplementation {
        TEXT, // Simple text I/O
        BUFFERED_TEXT // Buffered text I/O
    }

    // Common options for an input file path (required)
    @CommandLine.Option(
            names = {"-i", "--input"},
            description = "Path to input file.",
            required = true)
    private String input; // store input file path

    // Common options for an output file path (optional, defaults to 'output.txt')
    @CommandLine.Option(
            names = {"-o", "--output"},
            description = "Path to output file. If omitted, defaults to 'output.txt'."
    )
    private String output; // store output file path

    // Common option for selecting I/O implementation (optional, defaults to TEXT)
    @CommandLine.Option(
            names = {"-m", "--implementation"},
            description = "I/O implementation to use (default: ${DEFAULT-VALUE}, options: ${COMPLETION-CANDIDATES}).",
            defaultValue = "TEXT")
    protected AvailableInputOutputImplementation implementation; // store selected I/O implementation

    // Validate input and output file paths
    // Throws ExecutionException if validation fails
    public void validateInputs(CommandLine.Model.CommandSpec spec) {
        File inputFile = new File(input); // Create File object for input path

        if (!inputFile.exists()) { // Check if input file exists
            throw new CommandLine.ExecutionException(spec.commandLine(),
                    "Input file does not exist: " + input);
        }

        if (inputFile.isDirectory()) { // Check if input path is a directory
            throw new CommandLine.ExecutionException(spec.commandLine(),
                    "Input path is a directory, expected a file: " + input);
        }

        if (input.equals(output)) { // Check if input and output paths are the same
            throw new CommandLine.ExecutionException(spec.commandLine(),
                    "Input and output paths must be different files.");
        }
    }

    public String getInput() { return input; } // Getter for input file path
    public String getOutput() { return output; } // Getter for output file path

    // Getter for selected I/O implementation
    public AvailableInputOutputImplementation getImplementation() {
        return implementation;
    }

    public ch.heigvd.ios.Readable createReader() {
        return switch (implementation) {
            case TEXT -> new TextFileReader();
            case BUFFERED_TEXT -> new BufferedTextFileReader();
        };
    }

    public Writable createWriter() {
        return switch (implementation) {
            case TEXT -> new TextFileWriter();
            case BUFFERED_TEXT -> new BufferedTextFileWriter();
        };
    }
}
