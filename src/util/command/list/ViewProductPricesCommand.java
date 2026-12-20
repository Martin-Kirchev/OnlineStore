package util.command.list;

import product.price.ProductPriceService;
import util.command.Command;
import util.result.Result;

public class ViewProductPricesCommand implements Command {

    private final ProductPriceService receiver;
    private final int productID;

    public ViewProductPricesCommand(ProductPriceService receiver, int productID) {
        this.receiver = receiver;
        this.productID = productID;
    }

    @Override
    public Result execute() {
        return receiver.viewProductPrices(productID);
    }
}
