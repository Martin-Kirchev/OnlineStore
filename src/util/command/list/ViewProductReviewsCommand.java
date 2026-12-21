package util.command.list;

import product.review.ProductReviewService;
import util.command.Command;
import util.result.Result;

public class ViewProductReviewsCommand implements Command {

    private final ProductReviewService receiver;
    private final int productID;

    public ViewProductReviewsCommand(ProductReviewService receiver, int productID) {
        this.receiver = receiver;
        this.productID = productID;
    }

    @Override
    public Result execute() {
        return receiver.viewProductReviews(productID);
    }
}
