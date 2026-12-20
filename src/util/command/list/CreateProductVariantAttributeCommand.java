package util.command.list;

import product.variant.attribute.ProductVariantAttribute;
import product.variant.attribute.ProductVariantAttributeService;
import util.command.Command;
import util.result.Result;

public class CreateProductVariantAttributeCommand implements Command {

    private final ProductVariantAttributeService receiver;
    private final ProductVariantAttribute attribute;

    public CreateProductVariantAttributeCommand(ProductVariantAttributeService receiver, ProductVariantAttribute attribute) {
        this.receiver = receiver;
        this.attribute = attribute;
    }

    @Override
    public Result execute() {
        return receiver.create(attribute);
    }
}
