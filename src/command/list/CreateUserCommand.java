package command.list;

import command.BaseCommand;
import user.User;

public class CreateUserCommand extends BaseCommand {

    User user;

    public CreateUserCommand(User user) {
        this.user = user;
    }

    @Override
    public Void execute() {

        return this.getReceiver().registerAccount(user);
    }

}
