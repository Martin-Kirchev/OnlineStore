package util.command.list;

import product.ProductService;
import util.command.Command;
import util.input.create.CreateProductData;
import util.result.Result;

public class CreateProductCommand implements Command {

    private final ProductService receiver;
    private final CreateProductData data;

    public CreateProductCommand(ProductService receiver, CreateProductData data) {
        this.receiver = receiver;
        this.data = data;
    }

    @Override
    public Result execute() {
        return receiver.create(data);
    }
}
