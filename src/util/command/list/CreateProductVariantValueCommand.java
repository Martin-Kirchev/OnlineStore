package util.command.list;

import product.variant.value.ProductVariantValue;
import product.variant.value.ProductVariantValueService;
import util.command.Command;
import util.result.Result;

public class CreateProductVariantValueCommand implements Command {

    private final ProductVariantValueService receiver;
    private final ProductVariantValue value;

    public CreateProductVariantValueCommand(ProductVariantValueService receiver, ProductVariantValue value) {
        this.receiver = receiver;
        this.value = value;
    }

    @Override
    public Result execute() {
        return receiver.create(value);
    }
}
