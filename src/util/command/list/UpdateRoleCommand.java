package util.command.list;

import role.RoleService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateRoleCommand implements Command {

    private final RoleService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateRoleCommand(RoleService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
