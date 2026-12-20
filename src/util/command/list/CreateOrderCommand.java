package util.command.list;

import order.OrderService;
import util.command.Command;
import util.input.create.CreateOrderData;
import util.result.Result;

public class CreateOrderCommand implements Command {

    private final OrderService receiver;
    private final CreateOrderData data;

    public CreateOrderCommand(OrderService receiver, CreateOrderData data) {
        this.receiver = receiver;
        this.data = data;
    }

    @Override
    public Result execute() {
        return receiver.create(data);
    }
}
