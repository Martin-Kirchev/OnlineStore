package util.command.list;

import product.review.ProductReviewService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateProductReviewCommand implements Command {

    private final ProductReviewService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateProductReviewCommand(ProductReviewService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
