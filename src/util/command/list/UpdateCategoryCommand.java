package util.command.list;

import category.CategoryService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateCategoryCommand implements Command {

    private final CategoryService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateCategoryCommand(CategoryService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
