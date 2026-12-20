package util.command.list;

import product.variant.ProductVariantService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateProductVariantCommand implements Command {

    private final ProductVariantService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateProductVariantCommand(ProductVariantService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
