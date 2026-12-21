package util.input;

public class CommandInput<T> {

    private final String commandName;
    private final T parameter;

    public CommandInput(String commandName, T parameter) {
        this.commandName = commandName;
        this.parameter = parameter;
    }

    public String getCommandName() {
        return commandName;
    }

    public T getParameter() {
        return parameter;
    }
}
