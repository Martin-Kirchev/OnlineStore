package command;

import user.User;
import util.result.Result;

import java.util.LinkedList;

public class Controller {

    private final UserInterface ui;
    private User currentUser;


    public void start() {

        currentUser = ui.getLoginInput();
        Result authentication = Authenticator.check(currentUser);

        while(true) {

            LinkedList<Object> input = ui.getInput();

            Result authorization = Authorizator.check(currentUser);
            Command command = CommandCreator.create(input);

            Result commandResult = command.execute();

            //output/brake
        }
    }

}
