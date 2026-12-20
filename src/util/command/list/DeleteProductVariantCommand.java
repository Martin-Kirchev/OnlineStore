package util.command.list;

import product.variant.ProductVariantService;
import util.command.Command;
import util.result.Result;

public class DeleteProductVariantCommand implements Command {

    private final ProductVariantService receiver;
    private final int variantID;

    public DeleteProductVariantCommand(ProductVariantService receiver, int variantID) {
        this.receiver = receiver;
        this.variantID = variantID;
    }

    @Override
    public Result execute() {
        return receiver.delete(variantID);
    }
}
