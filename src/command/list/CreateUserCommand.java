package command.list;

import command.Command;
import user.User;
import user.UserService;
import util.result.Result;

public class CreateUserCommand implements Command {

    UserService receiver;
    User user;

    public CreateUserCommand(UserService receiver, User user) {
        this.receiver = receiver;
        this.user = user;
    }

    @Override
    public Result execute() {
        return receiver.createUser(user);
    }
}
