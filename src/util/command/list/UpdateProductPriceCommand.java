package util.command.list;

import product.price.ProductPriceService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateProductPriceCommand implements Command {

    private final ProductPriceService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateProductPriceCommand(ProductPriceService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
