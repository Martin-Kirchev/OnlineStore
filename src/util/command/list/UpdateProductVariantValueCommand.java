package util.command.list;

import product.variant.value.ProductVariantValueService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateProductVariantValueCommand implements Command {

    private final ProductVariantValueService receiver;
    private final UpdateFieldData input;

    public UpdateProductVariantValueCommand(ProductVariantValueService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
