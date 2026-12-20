package util.command.list;

import product.variant.combination.ProductVariantCombination;
import product.variant.combination.ProductVariantCombinationService;
import util.command.Command;
import util.result.Result;

public class RemoveProductVariantCombinationCommand implements Command {

    private final ProductVariantCombinationService receiver;
    private final ProductVariantCombination combination;

    public RemoveProductVariantCombinationCommand(ProductVariantCombinationService receiver, ProductVariantCombination combination) {
        this.receiver = receiver;
        this.combination = combination;
    }

    @Override
    public Result execute() {
        return receiver.remove(combination);
    }
}
