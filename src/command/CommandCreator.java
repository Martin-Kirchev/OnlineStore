package command;

import command.list.CreateUserCommand;
import user.User;

import java.util.LinkedList;

public class CommandCreator {

    private final StoreService receiver;

    public Command create(LinkedList<Object> input) {

        String commandName= input.get(0).toString();
        Command command = null;

        switch (commandName) {

            case "register user": command = new CreateUserCommand(receiver, (User) input.get(1)); break;


        };


        return  command;
    }

}
