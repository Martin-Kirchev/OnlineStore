package util.input.create;

import product.Product;
import product.price.ProductPrice;

public class CreateProductData {

    private final Product product;
    private final ProductPrice initialPrice;

    public CreateProductData(Product product, ProductPrice initialPrice) {
        this.product = product;
        this.initialPrice = initialPrice;
    }

    public Product getProduct() {
        return product;
    }

    public ProductPrice getInitialPrice() {
        return initialPrice;
    }
}
