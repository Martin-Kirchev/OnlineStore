package util.command.list;

import product.variant.attribute.ProductVariantAttributeService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateProductVariantAttributeCommand implements Command {

    private final ProductVariantAttributeService receiver;
    private final UpdateFieldData input;

    public UpdateProductVariantAttributeCommand(ProductVariantAttributeService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
