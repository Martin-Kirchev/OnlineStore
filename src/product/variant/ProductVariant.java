package product.variant;

import util.entity.BaseEntity;

public class ProductVariant extends BaseEntity {

    private int productId;
    private int quantity;

    public ProductVariant(int id, int productId, int quantity) {

        this.setId(id);
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
