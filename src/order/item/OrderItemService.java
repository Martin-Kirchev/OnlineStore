package order.item;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import util.result.Result;

public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderItemValidator orderItemValidator;

    public OrderItemService(OrderItemRepository orderItemRepository, OrderItemValidator orderItemValidator) {

        this.orderItemRepository = orderItemRepository;
        this.orderItemValidator = orderItemValidator;
    }

    public Result addItems(int orderID, LinkedList<OrderItem> items) {

        Result result = validateItems(orderID, items);
        if (result.getState() == util.result.ResultState.FAILED)
            return result;

        items.forEach(orderItemRepository::add);
        return Result.successful("Order items added successfully.");
    }

    public void removeOrderItems(int orderID) {

        orderItemRepository.removeOrderID(orderID);
    }

    public void removeProductVariant(int productVariantID) {

        orderItemRepository.removeProductID(productVariantID);
    }

    public Result validateItems(int orderID, LinkedList<OrderItem> items) {

        if (items == null || items.isEmpty())
            return Result.failed("An order must have at least one valid item.");

        Set<Integer> productVariantIDs = new HashSet<>();

        for (OrderItem item : items) {

            if (! orderItemValidator.validate(item) || item.getOrderID() != orderID)
                return Result.failed("Invalid order item data.");

            if (! orderItemRepository.isUnique(orderID, item.getProductVariantID()))
                return Result.failed("Order item already exists.");

            if (! productVariantIDs.add(item.getProductVariantID()))
                return Result.failed("A product variant can only appear once in an order.");
        }

        return Result.successful("Order items are valid.");
    }

    public LinkedList<OrderItem> findOrderItems(int orderID) {

        return orderItemRepository.findOrderItems(orderID);
    }

}
