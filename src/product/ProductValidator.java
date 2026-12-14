package product;

import util.validator.BaseValidator;
import util.list.RegexList;

public class ProductValidator extends BaseValidator<Product> {

    @Override
    public boolean validate(Product product) {

        return isNotNull(product) &&
                validateField(product.getId()) &&
                validateField(product.getName(), RegexList.productName) &&
                validateField(product.getDescription(), RegexList.productDescription);
    }
}
