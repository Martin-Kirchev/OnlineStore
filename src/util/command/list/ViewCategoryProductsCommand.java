package util.command.list;

import category.CategoryService;
import util.command.Command;
import util.result.Result;

public class ViewCategoryProductsCommand implements Command {

    private final CategoryService receiver;
    private final int categoryID;

    public ViewCategoryProductsCommand(CategoryService receiver, int categoryID) {
        this.receiver = receiver;
        this.categoryID = categoryID;
    }

    @Override
    public Result execute() {
        return receiver.viewProducts(categoryID);
    }
}
