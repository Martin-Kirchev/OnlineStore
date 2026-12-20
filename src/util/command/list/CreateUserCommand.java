package util.command.list;

import util.command.Command;
import user.User;
import user.UserService;
import util.result.Result;

public class CreateUserCommand implements Command {

    private final UserService receiver;
    private final User user;

    public CreateUserCommand(UserService receiver, User user) {
        this.receiver = receiver;
        this.user = user;
    }

    @Override
    public Result execute() {
        return receiver.create(user);
    }
}
