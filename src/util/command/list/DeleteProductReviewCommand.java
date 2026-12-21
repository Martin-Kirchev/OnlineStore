package util.command.list;

import product.review.ProductReviewService;
import util.command.Command;
import util.result.Result;

public class DeleteProductReviewCommand implements Command {

    private final ProductReviewService receiver;
    private final int reviewID;

    public DeleteProductReviewCommand(ProductReviewService receiver, int reviewID) {
        this.receiver = receiver;
        this.reviewID = reviewID;
    }

    @Override
    public Result execute() {
        return receiver.delete(reviewID);
    }
}
