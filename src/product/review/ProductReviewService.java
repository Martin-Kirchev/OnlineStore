package product.review;

import product.ProductRepository;

import user.User;
import user.UserRepository;
import util.list.RegexList;
import util.result.Result;
import java.util.LinkedList;

public class ProductReviewService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductReviewRepository reviewRepository;
    private final ProductReviewValidator reviewValidator;

    public ProductReviewService(UserRepository userRepository, ProductRepository productRepository, ProductReviewRepository reviewRepository, ProductReviewValidator reviewValidator) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
        this.reviewValidator = reviewValidator;
    }

    public Result createProductReview(ProductReview review) {

        if (! reviewValidator.validate(review))
            return Result.failed("Invalid product review data.");

        if (! reviewRepository.isUnique(review))
            return Result.failed("This user has already reviewed this product.");

        if (userRepository.findByID(review.getUserID()) == null)
            return Result.failed("Review user was not found.");

        if (productRepository.findByID(review.getProductID()) == null)
            return Result.failed("Review product was not found.");

        reviewRepository.add(review);
        return Result.successful("Product review created successfully.");
    }

    public Result deleteProductReview(int reviewID) {

        ProductReview review = reviewRepository.findByID(reviewID);
        if (review == null)
            return Result.failed("Product review doesn't exist.");

        reviewRepository.remove(review);
        return Result.successful("Product review deleted successfully.");
    }

    public Result updateProductReview(int reviewID, String field, String value) {

        ProductReview review = reviewRepository.findByID(reviewID);
        if (review == null)
            return Result.failed("Product review was not found.");

        return switch (field) {

            case "rating" -> updateReviewRating(review, value);
            case "description" -> updateReviewDescription(review, value);

            default -> Result.failed("Unknown product review field.");
        };
    }

    public Result viewProductReviews(int productID) {

        Product product = productRepository.findByID(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        LinkedList<ProductReview> reviews = reviewRepository.findProductReviews(productID);
        if (reviews == null)
            return Result.successful("No product reviews found.", "No reviews for this product.");

        return Result.successful("Product reviews loaded.", formatProductReviews(reviews));
    }

    private String formatProductReviews(LinkedList<ProductReview> reviews) {

        StringBuilder view = new StringBuilder();

        for (ProductReview review : reviews) {

            User reviewer = userRepository.findByID(review.getUserID());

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
