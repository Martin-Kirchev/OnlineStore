package util.command.list;

import product.variant.ProductVariantService;
import util.command.Command;
import util.input.create.CreateProductVariantData;
import util.result.Result;

public class CreateProductVariantCommand implements Command {

    private final ProductVariantService receiver;
    private final CreateProductVariantData data;

    public CreateProductVariantCommand(ProductVariantService receiver, CreateProductVariantData data) {
        this.receiver = receiver;
        this.data = data;
    }

    @Override
    public Result execute() {
        return receiver.create(data);
    }
}
