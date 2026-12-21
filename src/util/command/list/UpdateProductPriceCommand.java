package util.command.list;

import product.price.ProductPriceService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateProductPriceCommand implements Command {

    private final ProductPriceService receiver;
    private final UpdateFieldData input;

    public UpdateProductPriceCommand(ProductPriceService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
