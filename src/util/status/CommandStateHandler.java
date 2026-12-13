package util.status;

import command.Command;

public class CommandStateHandler {

    private CommandState state = CommandState.DEFAULT;
    private String errorMessage = null;
    private Object data = null;

    public void executeCommand(Command command) {

        this.state = CommandState.WORKING;

        try {

            this.data = command.execute();
            this.state = CommandState.SUCCESSFUL;

        } catch (LogicException e) {

            this.state = CommandState.LOGIC_ERROR_OCCURRED;
            this.errorMessage = String.format("Command: %s wasn't successful!\n Error message: %s",
                                            command.getClass().getName(), e.getMessage());
        } catch (Exception e) {

            this.state = CommandState.CODE_ERROR_OCCURRED;
            this.errorMessage = e.getMessage();
        }
    }

    public CommandState getState() {
        return state;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public Object getData() {
        return data;
    }
}
