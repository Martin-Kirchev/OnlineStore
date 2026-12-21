package util.command.list;

import role.RoleService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateRoleCommand implements Command {

    private final RoleService receiver;
    private final UpdateFieldData input;

    public UpdateRoleCommand(RoleService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
