package util.input.create;

public class CreateProductReviewData {

    private final int userID;
    private final String productName;
    private final int rating;
    private final String description;

    public CreateProductReviewData(int userID, String productName, int rating, String description) {
        this.userID = userID;
        this.productName = productName;
        this.rating = rating;
        this.description = description;
    }

    public int getUserID() {
        return userID;
    }

    public String getProductName() {
        return productName;
    }

    public int getRating() {
        return rating;
    }

    public String getDescription() {
        return description;
    }
}
