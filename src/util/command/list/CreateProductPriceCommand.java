package util.command.list;

import product.price.ProductPrice;
import product.price.ProductPriceService;
import util.command.Command;
import util.result.Result;

public class CreateProductPriceCommand implements Command {

    private final ProductPriceService receiver;
    private final ProductPrice price;

    public CreateProductPriceCommand(ProductPriceService receiver, ProductPrice price) {
        this.receiver = receiver;
        this.price = price;
    }

    @Override
    public Result execute() {
        return receiver.create(price);
    }
}
