package product.price;

import util.validator.BaseValidator;
import util.list.RegexList;

public class ProductPriceValidator extends BaseValidator<ProductPrice> {

    @Override
    public boolean validate(ProductPrice price) {

        return isNotNull(price) &&
                validateField(price.getId()) &&
                validateField(price.getProductId()) &&
                validateField(price.getTimestamp(), RegexList.timestamp) &&
                validateField(price.getPrice());
    }

}
