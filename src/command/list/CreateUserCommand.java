package command.list;

import command.BaseCommand;
import command.StoreService;
import user.User;
import util.result.Result;

public class CreateUserCommand extends BaseCommand {

    User user;

    public CreateUserCommand(StoreService receiver, User user) {
        super(receiver);

        this.user = user;
    }

    @Override
    public Result execute() {
        return this.getReceiver().createUser(user);
    }

}
