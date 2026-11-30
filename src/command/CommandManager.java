package command;

public class CommandManager {

    private Command command;


    public void setCommand(Command command) {
        this.command = command;
    }

    public void execute() {
        command.execute();
    }

    public boolean isNull() {
        return this.command == null;
    }

}
