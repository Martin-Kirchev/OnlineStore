package util.command.list;

import user.UserService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateUserCommand implements Command {

    private final UserService receiver;
    private final UpdateFieldData input;

    public UpdateUserCommand(UserService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
