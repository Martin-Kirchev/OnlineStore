package util.command.list;

import product.variant.attribute.ProductVariantAttributeService;
import util.command.Command;
import util.result.Result;

public class ViewProductVariantAttributeCommand implements Command {

    private final ProductVariantAttributeService receiver;
    private final int attributeID;

    public ViewProductVariantAttributeCommand(ProductVariantAttributeService receiver, int attributeID) {
        this.receiver = receiver;
        this.attributeID = attributeID;
    }

    @Override
    public Result execute() {
        return receiver.viewAttribute(attributeID);
    }
}
