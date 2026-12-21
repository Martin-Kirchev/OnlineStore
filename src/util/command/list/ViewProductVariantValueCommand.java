package util.command.list;

import product.variant.value.ProductVariantValueService;
import util.command.Command;
import util.result.Result;

public class ViewProductVariantValueCommand implements Command {

    private final ProductVariantValueService receiver;
    private final int valueID;

    public ViewProductVariantValueCommand(ProductVariantValueService receiver, int valueID) {
        this.receiver = receiver;
        this.valueID = valueID;
    }

    @Override
    public Result execute() {
        return receiver.viewValue(valueID);
    }
}
