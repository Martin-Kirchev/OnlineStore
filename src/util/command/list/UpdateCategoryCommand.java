package util.command.list;

import category.CategoryService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateCategoryCommand implements Command {

    private final CategoryService receiver;
    private final UpdateFieldData input;

    public UpdateCategoryCommand(CategoryService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
