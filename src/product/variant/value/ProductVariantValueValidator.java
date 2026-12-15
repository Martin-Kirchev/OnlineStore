package product.variant.value;

import util.validator.BaseValidator;
import util.list.RegexList;

public class ProductVariantValueValidator extends BaseValidator<ProductVariantValue> {

    @Override
    public boolean validate(ProductVariantValue value) {

        return isNotNull(value) &&
                validateField(value.getName(), RegexList.baseName);
    }

}
