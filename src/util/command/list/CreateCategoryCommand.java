package util.command.list;

import category.Category;
import category.CategoryService;
import util.command.Command;
import util.result.Result;

public class CreateCategoryCommand implements Command {

    private final CategoryService receiver;
    private final Category category;

    public CreateCategoryCommand(CategoryService receiver, Category category) {
        this.receiver = receiver;
        this.category = category;
    }

    @Override
    public Result execute() {
        return receiver.create(category);
    }
}
