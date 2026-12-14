package product.variant.attribute;

import util.validator.BaseValidator;
import util.list.RegexList;

public class ProductVariantAttributeValidator extends BaseValidator<ProductVariantAttribute> {

    @Override
    public boolean validate(ProductVariantAttribute attribute) {

        return isNotNull(attribute) &&
                validateField(attribute.getId()) &&
                validateField(attribute.getName(), RegexList.baseName);
    }

}
