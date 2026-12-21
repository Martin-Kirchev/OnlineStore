package product.review;

import product.Product;
import product.ProductService;

import user.User;
import user.UserService;
import util.list.RegexList;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.service.BaseService;
import java.util.LinkedList;

public class ProductReviewService extends BaseService<ProductReview, ProductReview> {

    private final ProductReviewRepository reviewRepository;
    private final ProductReviewValidator reviewValidator;
    private UserService userService;
    private ProductService productService;

    public ProductReviewService(ProductReviewRepository reviewRepository, ProductReviewValidator reviewValidator) {

        super(reviewRepository, reviewValidator);

        this.reviewRepository = reviewRepository;
        this.reviewValidator = reviewValidator;
    }

    public void connect(UserService userService, ProductService productService) {
        this.userService = userService;
        this.productService = productService;
    }

    public Result viewProductReviews(int productID) {

        Product product = productService.findProductByID(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        LinkedList<ProductReview> reviews = reviewRepository.findProductReviews(productID);
        if (reviews == null)
            return Result.successful("No product reviews found.", "No reviews for this product.");

        return Result.successful("Product reviews loaded.", formatProductReviews(reviews));
    }

    @Override
    protected ProductReview createInstance(ProductReview data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(ProductReview review, ProductReview data) {

        if (userService.findUserByID(review.getUserID()) == null)
            return Result.failed("Review user was not found.");

        if (productService.findProductByID(review.getProductID()) == null)
            return Result.failed("Review product was not found.");

        return Result.successful("Product review references are valid.");
    }

    @Override
    protected Result addRelatedInformation(ProductReview review, ProductReview data) {
        return Result.successful("Product review created successfully.");
    }

    @Override
    protected Result deleteRelatedInformation(ProductReview review) {
        return Result.successful("Product review has no related records.");
    }

    @Override
    protected Result updateInstance(ProductReview review, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "rating" -> updateReviewRating(review, changes.getValue());
            case "description" -> updateReviewDescription(review, changes.getValue());

            default -> Result.failed("Unknown product review field.");
        };
    }

    public void removeProductReviews(int productID) {

        reviewRepository.removeProductID(productID);
    }

    public void removeUserReviews(int userID) {
        reviewRepository.removeUserID(userID);
    }

    private String formatProductReviews(LinkedList<ProductReview> reviews) {

        StringBuilder view = new StringBuilder();

        for (ProductReview review : reviews) {

            User reviewer = userService.findUserByID(review.getUserID());

            String reviewerDetails = reviewer == null ? "Unknown user" : reviewer.toString();

            view.append(String.format("Review #%d by %s\n Rating: %d\n Date: %s\n%s\n",
                    review.getID(), reviewerDetails, review.getRating(),
                    review.getTimestamp(), review.getDescription()));
        }

        return view.toString();
    }

    private Result updateReviewRating(ProductReview review, String value) {

        if (! reviewValidator.validateInteger(value))
            return Result.failed("Invalid rating.");

        int rating = Integer.parseInt(value);
        if (! reviewValidator.validateField(rating))
            return Result.failed("Invalid rating.");

        review.setRating(rating);
        return Result.successful("Rating updated successfully.");
    }

    private Result updateReviewDescription(ProductReview review, String value) {

        if (! reviewValidator.validateField(value, RegexList.reviewDescription))
            return Result.failed("Invalid description.");

        review.setDescription(value);
        return Result.successful("Description updated successfully.");
    }
}
