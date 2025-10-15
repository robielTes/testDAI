package ch.heigvd.commands;

import picocli.CommandLine;

import java.io.File;

@CommandLine.Command(
        description = "A small CLI project that encrypt & decrypt file Java IOs.",
        version = "1.0.0",
        subcommands = {
                ch.heigvd.commands.Encryption.class,
                ch.heigvd.commands.Decryption.class
        },
        scope = CommandLine.ScopeType.INHERIT,
        mixinStandardHelpOptions = true
)
public class Root {
    public enum AvailableInputOutputImplementation {
        TEXT,
        BUFFERED_TEXT
    }

    @CommandLine.Option(
            names = {"-i", "--input"},
            description = "Path to input file.",
            required = true)
    private String input;

    @CommandLine.Option(
            names = {"-o", "--output"},
            description = "Path to output file. If omitted, defaults to 'output.txt'."
    )
    private String output;

    @CommandLine.Option(
            names = {"-m", "--implementation"},
            description = "I/O implementation to use (default: ${DEFAULT-VALUE}, options: ${COMPLETION-CANDIDATES}).",
            defaultValue = "TEXT")
    protected AvailableInputOutputImplementation implementation;

    public void validateInputs(CommandLine.Model.CommandSpec spec) {
        File inputFile = new File(input);

        if (!inputFile.exists()) {
            throw new CommandLine.ExecutionException(spec.commandLine(),
                    "Input file does not exist: " + input);
        }

        if (inputFile.isDirectory()) {
            throw new CommandLine.ExecutionException(spec.commandLine(),
                    "Input path is a directory, expected a file: " + input);
        }

        if (input.equals(output)) {
            throw new CommandLine.ExecutionException(spec.commandLine(),
                    "Input and output paths must be different files.");
        }
    }

    public String getInput() { return input; }
    public String getOutput() { return output; }

    public AvailableInputOutputImplementation getImplementation() {
        return implementation;
    }
}
