package util.command.list;

import category.CategoryService;
import util.command.Command;
import util.result.Result;

public class AddProductToCategoryCommand implements Command {

    private final CategoryService receiver;
    private final int categoryID;
    private final int productID;

    public AddProductToCategoryCommand(CategoryService receiver, int categoryID, int productID) {
        this.receiver = receiver;
        this.categoryID = categoryID;
        this.productID = productID;
    }

    @Override
    public Result execute() {
        return receiver.addProduct(categoryID, productID);
    }
}
