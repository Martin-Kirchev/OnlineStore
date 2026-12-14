package order.item;

import util.repository.Repository;

import java.util.LinkedList;

public class OrderItemRepository implements Repository<OrderItem> {

    private final LinkedList<OrderItem> repository = new LinkedList<>();

    @Override
    public void add(OrderItem item) {
        repository.add(item);
    }

    @Override
    public void remove(OrderItem item) {
        repository.remove(item);
    }
}
