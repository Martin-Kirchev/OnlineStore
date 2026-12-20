package util.command.list;

import order.OrderService;
import util.command.Command;
import util.result.Result;

public class ViewOrderCommand implements Command {

    private final OrderService receiver;
    private final int orderID;

    public ViewOrderCommand(OrderService receiver, int orderID) {
        this.receiver = receiver;
        this.orderID = orderID;
    }

    @Override
    public Result execute() {
        return receiver.viewOrder(orderID);
    }
}
