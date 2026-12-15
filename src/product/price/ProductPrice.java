package product.price;

import util.entity.BaseEntity;

public class ProductPrice extends BaseEntity {

    int productID;
    String timestamp;
    double price;

    public ProductPrice(int id, int productID, String timestamp, double price) {

        this.setID(id);
        this.productID = productID;
        this.timestamp = timestamp;
        this.price = price;
    }

    public int getProductID() {
        return this.productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Price #%d: %s (%s)", getID(), price, timestamp);
    }

}
