package product.review;

import util.validator.BaseValidator;
import util.list.RegexList;

public class ProductReviewValidator extends BaseValidator<ProductReview> {

    @Override
    public boolean validate(ProductReview review) {

        return isNotNull(review) &&
                validateField(review.getUserId()) &&
                validateField(review.getProductId()) &&
                validateField(review.getRating()) &&
                validateField(review.getDescription(), RegexList.reviewDescription) &&
                validateField(review.getTimestamp(), RegexList.timestamp);
    }

}
