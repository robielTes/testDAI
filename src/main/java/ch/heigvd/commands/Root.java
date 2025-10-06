package ch.heigvd.commands;

import picocli.CommandLine;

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
            description = "Path to output file.",
            required = true)
    private String output;

  @CommandLine.Option(
      names = {"-m", "--implementation"},
      description = "The implementation to use (possible values: ${COMPLETION-CANDIDATES}).",
      required = true)
  protected AvailableInputOutputImplementation implementation;

    public String getInput() { return input; }
    public String getOutput() { return output; }

  public AvailableInputOutputImplementation getImplementation() {
    return implementation;
  }
}
