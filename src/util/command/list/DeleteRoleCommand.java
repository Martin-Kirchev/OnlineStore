package util.command.list;

import role.RoleService;
import util.command.Command;
import util.result.Result;

public class DeleteRoleCommand implements Command {

    private final RoleService receiver;
    private final int roleID;

    public DeleteRoleCommand(RoleService receiver, int roleID) {
        this.receiver = receiver;
        this.roleID = roleID;
    }

    @Override
    public Result execute() {
        return receiver.delete(roleID);
    }
}
