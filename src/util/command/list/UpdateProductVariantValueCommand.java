package util.command.list;

import product.variant.value.ProductVariantValueService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateProductVariantValueCommand implements Command {

    private final ProductVariantValueService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateProductVariantValueCommand(ProductVariantValueService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
