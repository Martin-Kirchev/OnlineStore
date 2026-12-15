package product.review;

import util.entity.BaseEntity;

public class ProductReview extends BaseEntity {

    int userID;
    int productID;
    int rating;
    String description;
    String timestamp;

    public ProductReview(int ID, int userID, int productID, int rating, String description, String timestamp) {

        this.setID(ID);
        this.userID = userID;
        this.productID = productID;
        this.rating = rating;
        this.description = description;
        this.timestamp = timestamp;
    }

    public int getUserID() {
        return this.userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getProductID() {
        return this.productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public int getRating() {
        return this.rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

}
