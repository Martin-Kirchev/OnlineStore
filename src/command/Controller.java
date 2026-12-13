package command;

import util.status.CommandStateHandler;

import java.util.LinkedList;

public class Controller {

    private final UserInterface ui = UserInterface.getInstance();


    public void start() {

        LinkedList<Object> input = ui.getInput();

        Command command = CommandCreator.create(input);

        CommandStateHandler stateHandler = new CommandStateHandler();
        stateHandler.executeCommand(command);


    }

}
