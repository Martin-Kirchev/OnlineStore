package util.input.create;

public class CreateProductPriceData {

    private final String productName;
    private final double price;

    public CreateProductPriceData(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}
