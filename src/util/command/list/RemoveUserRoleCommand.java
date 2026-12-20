package util.command.list;

import user.UserService;
import util.command.Command;
import util.result.Result;

public class RemoveUserRoleCommand implements Command {

    private final UserService receiver;
    private final int userID;
    private final int roleID;

    public RemoveUserRoleCommand(UserService receiver, int userID, int roleID) {
        this.receiver = receiver;
        this.userID = userID;
        this.roleID = roleID;
    }

    @Override
    public Result execute() {
        return receiver.removeUserRole(userID, roleID);
    }
}
