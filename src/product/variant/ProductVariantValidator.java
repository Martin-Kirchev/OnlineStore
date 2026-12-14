package product.variant;

import util.validator.BaseValidator;

public class ProductVariantValidator extends BaseValidator<ProductVariant> {

    @Override
    public boolean validate(ProductVariant variant) {

        return isNotNull(variant) &&
                validateField(variant.getId()) &&
                validateField(variant.getProductId()) &&
                validateField(variant.getQuantity());
    }

}
