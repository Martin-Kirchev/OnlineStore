package product.variant;

import util.entity.BaseEntity;

public class ProductVariant extends BaseEntity {

    private int productID;
    private int quantity;

    public ProductVariant(int id, int productID, int quantity) {

        this.setID(id);
        this.productID = productID;
        this.quantity = quantity;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("Variant #%d, quantity %d", getID(), quantity);
    }

}
