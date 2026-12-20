package order.item;

import util.repository.Repository;

import java.util.LinkedList;
import java.util.stream.Collectors;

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

    public boolean isUnique(int orderID, int productVariantID) {
        return repository.stream()
                            .noneMatch(item -> item.getOrderID() == orderID &&
                                                            item.getProductVariantID() == productVariantID);
    }

    public void removeOrderID(int orderID) {
        repository.removeIf(item -> item.getOrderID() == orderID);
    }

    public void removeProductID(int productVariantID) {

        repository.stream()
                    .filter(item -> item.getProductVariantID() == productVariantID)
                    .forEach(item -> item.setProductVariantID(-1));
    }



    public LinkedList<OrderItem> findOrderItems(int orderID) {
        return repository.stream()
                            .filter(item -> item.getOrderID() == orderID)
                            .collect(Collectors.toCollection(LinkedList::new));
    }

}
