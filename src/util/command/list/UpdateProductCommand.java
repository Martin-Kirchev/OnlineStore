package util.command.list;

import product.ProductService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateProductCommand implements Command {

    private final ProductService receiver;
    private final UpdateFieldData input;

    public UpdateProductCommand(ProductService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
