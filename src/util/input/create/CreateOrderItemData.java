package util.input.create;

public class CreateOrderItemData {

    private final int productVariantID;
    private final int quantity;

    public CreateOrderItemData(int productVariantID, int quantity) {
        this.productVariantID = productVariantID;
        this.quantity = quantity;
    }

    public int getProductVariantID() {
        return productVariantID;
    }

    public int getQuantity() {
        return quantity;
    }
}
