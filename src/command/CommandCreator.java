package command;

import command.list.CommandList;
import command.list.CreateUserCommand;
import user.User;

import java.util.LinkedList;

public class CommandCreator {

    public static Command create(LinkedList<Object> input) {

        CommandList commandList = (CommandList) input.get(0);
        Command command = null;

        switch (commandList) {

            case REGISTER_USER: command = new CreateUserCommand((User) input.get(1)); break;


        };


        return  command;
    }

}
