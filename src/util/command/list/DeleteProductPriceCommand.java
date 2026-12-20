package util.command.list;

import product.price.ProductPriceService;
import util.command.Command;
import util.result.Result;

public class DeleteProductPriceCommand implements Command {

    private final ProductPriceService receiver;
    private final int priceID;

    public DeleteProductPriceCommand(ProductPriceService receiver, int priceID) {
        this.receiver = receiver;
        this.priceID = priceID;
    }

    @Override
    public Result execute() {
        return receiver.delete(priceID);
    }
}
