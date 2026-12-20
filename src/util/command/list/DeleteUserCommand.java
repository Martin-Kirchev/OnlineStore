package util.command.list;

import user.UserService;
import util.command.Command;
import util.result.Result;

public class DeleteUserCommand implements Command {

    private final UserService receiver;
    private final int userID;

    public DeleteUserCommand(UserService receiver, int userID) {
        this.receiver = receiver;
        this.userID = userID;
    }

    @Override
    public Result execute() {
        return receiver.delete(userID);
    }
}
