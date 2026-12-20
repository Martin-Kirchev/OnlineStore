package product.variant.combination;

import util.validator.BaseValidator;

public class ProductVariantCombinationValidator extends BaseValidator<ProductVariantCombination> {

    @Override
    public boolean validate(ProductVariantCombination combination) {
        return isNotNull(combination);
    }
}
