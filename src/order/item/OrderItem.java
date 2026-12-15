package order.item;

public class OrderItem {

    private int orderID;
    private int productVariantID;
    private int quantity;

    public OrderItem(int orderID, int productVariantID, int quantity) {
        this.orderID = orderID;
        this.productVariantID = productVariantID;
        this.quantity = quantity;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getProductVariantID() {
        return productVariantID;
    }

    public void setProductVariantID(int productVariantID) {
        this.productVariantID = productVariantID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
