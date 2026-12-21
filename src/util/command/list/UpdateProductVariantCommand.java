package util.command.list;

import product.variant.ProductVariantService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateProductVariantCommand implements Command {

    private final ProductVariantService receiver;
    private final UpdateFieldData input;

    public UpdateProductVariantCommand(ProductVariantService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
