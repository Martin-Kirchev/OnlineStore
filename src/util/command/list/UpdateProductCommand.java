package util.command.list;

import product.ProductService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;
import util.result.Result;

public class UpdateProductCommand implements Command {

    private final ProductService receiver;
    private final UpdateInput<UpdateFieldData> input;

    public UpdateProductCommand(ProductService receiver, UpdateInput<UpdateFieldData> input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
