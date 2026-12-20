package util.command.list;

import product.ProductService;
import util.command.Command;
import util.result.Result;

public class ViewProductCommand implements Command {

    private final ProductService receiver;
    private final int productID;

    public ViewProductCommand(ProductService receiver, int productID) {
        this.receiver = receiver;
        this.productID = productID;
    }

    @Override
    public Result execute() {
        return receiver.viewProduct(productID);
    }
}
