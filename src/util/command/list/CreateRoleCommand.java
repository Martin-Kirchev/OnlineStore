package util.command.list;

import role.Role;
import role.RoleService;
import util.command.Command;
import util.result.Result;

public class CreateRoleCommand implements Command {

    private final RoleService receiver;
    private final Role role;

    public CreateRoleCommand(RoleService receiver, Role role) {
        this.receiver = receiver;
        this.role = role;
    }

    @Override
    public Result execute() {
        return receiver.create(role);
    }
}
