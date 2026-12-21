package util.command.list;

import order.OrderService;
import util.command.Command;
import util.input.update.UpdateFieldData;
import util.result.Result;

public class UpdateOrderCommand implements Command {

    private final OrderService receiver;
    private final UpdateFieldData input;

    public UpdateOrderCommand(OrderService receiver, UpdateFieldData input) {
        this.receiver = receiver;
        this.input = input;
    }

    @Override
    public Result execute() {
        return receiver.update(input);
    }
}
