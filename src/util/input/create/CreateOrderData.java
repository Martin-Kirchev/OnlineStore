package util.input.create;

import order.Order;
import order.item.OrderItem;
import payment.Payment;

import java.util.LinkedList;

public class CreateOrderData {

    private final Order order;
    private final Payment payment;
    private final LinkedList<OrderItem> items;

    public CreateOrderData(Order order, Payment payment, LinkedList<OrderItem> items) {
        this.order = order;
        this.payment = payment;
        this.items = items;
    }

    public Order getOrder() {
        return order;
    }

    public Payment getPayment() {
        return payment;
    }

    public LinkedList<OrderItem> getItems() {
        return items;
    }
}
