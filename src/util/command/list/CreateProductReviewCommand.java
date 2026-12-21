package util.command.list;

import product.review.ProductReview;
import product.review.ProductReviewService;
import util.command.Command;
import util.result.Result;

public class CreateProductReviewCommand implements Command {

    private final ProductReviewService receiver;
    private final ProductReview review;

    public CreateProductReviewCommand(ProductReviewService receiver, ProductReview review) {
        this.receiver = receiver;
        this.review = review;
    }

    @Override
    public Result execute() {
        return receiver.create(review);
    }
}
