package util.command.list;

import product.variant.attribute.ProductVariantAttributeService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateProductVariantAttributeCommand implements Command {

    private final ProductVariantAttributeService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateProductVariantAttributeCommand(ProductVariantAttributeService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
