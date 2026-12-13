package command.list;

import command.BaseCommand;
import command.StoreService;
import user.User;

public class CreateUserCommand extends BaseCommand {

    User user;

    public CreateUserCommand(StoreService receiver, User user) {
        super(receiver);

        this.user = user;
    }

    @Override
    public Result execute() {

        return this.getReceiver().registerAccount(user);
    }

}
