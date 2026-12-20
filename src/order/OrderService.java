package order;

import java.util.LinkedList;

import order.item.OrderItem;
import order.item.OrderItemService;
import payment.Payment;
import payment.PaymentService;
import product.variant.ProductVariant;
import product.variant.ProductVariantService;
import user.User;
import user.UserService;
import util.input.create.CreateOrderData;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.result.ResultState;
import util.service.BaseService;


public class OrderService extends BaseService<Order, CreateOrderData, UpdateFieldData> {

    private final OrderRepository orderRepository;
    private final OrderValidator orderValidator;
    private final OrderItemService orderItemService;
    private final ProductVariantService variantService;
    private final UserService userService;
    private final PaymentService paymentService;

    public OrderService(OrderRepository orderRepository, OrderValidator orderValidator, OrderItemService orderItemService, ProductVariantService variantService, UserService userService, PaymentService paymentService) {

        super(orderRepository, orderValidator);

        this.orderRepository = orderRepository;
        this.orderValidator = orderValidator;
        this.orderItemService = orderItemService;
        this.variantService = variantService;
        this.userService = userService;
        this.paymentService = paymentService;
    }

    public Result viewOrder(int orderID) {

        Order order = orderRepository.findByID(orderID);
        if (order == null)
            return Result.failed("Order was not found.");

        User user = userService.findUserByID(order.getUserID());
        Payment payment = paymentService.findPaymentByID(order.getPaymentID());

        StringBuilder view = new StringBuilder(order.toString());

        view.append(String.format("User: %s\n", user));
        view.append(String.format("Payment: %s\n Items:\n", payment));

        for (OrderItem item : orderItemService.findOrderItems(orderID)) {

            ProductVariant variant = variantService.findVariantByID(item.getProductVariantID());

            view.append(String.format("- %s, ordered quantity %d\n", variant, item.getQuantity()));
        }

        return Result.successful("Order details loaded.", view.toString());
    }

    @Override
    protected Order createInstance(CreateOrderData data) {
        return data.getOrder();
    }

    @Override
    protected Result validateRelatedReferences(Order order, CreateOrderData data) {

        if (data.getItems() == null || data.getItems().isEmpty())
            return Result.failed("An order must have at least one item.");

        if (data.getPayment() == null)
            return Result.failed("Payment is required.");

        if (userService.findUserByID(order.getUserID()) == null)
            return Result.failed("Order user was not found.");

        return validateOrderItems(order, data.getItems());
    }

    @Override
    protected Result addRelatedInformation(Order order, CreateOrderData data) {

        Result result;

        result = paymentService.create(data.getPayment());
        if (result.getState() == ResultState.FAILED)
            return result;

        order.setPaymentID(data.getPayment().getID());

        result = saveOrderItemsAndDeductStock(data.getItems());
        if (result.getState() == ResultState.FAILED)
            return result;

        return Result.successful("Order details saved.");
    }

    @Override
    protected Result deleteRelatedInformation(Order order) {

        orderItemService.removeOrderItems(order.getID());

        Result result = paymentService.delete(order.getPaymentID());
        if (result.getState() == ResultState.FAILED)
            return result;

        return Result.successful("Order details deleted.");
    }

    @Override
    protected Result updateInstance(Order order, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "timestamp" -> updateTimestamp(order, changes.getValue());
            case "user id" -> updateUserID(order, changes.getValue());

            default -> Result.failed("Unknown order field.");
        };
    }

    public void removeUserID(int userID) {
        orderRepository.removeUserID(userID);
    }

    private Result validateOrderItems(Order order, LinkedList<OrderItem> items) {

        Result result = orderItemService.validateItems(order.getID(), items);
        if (result.getState() == ResultState.FAILED)
            return result;

        for (OrderItem item : items) {

            ProductVariant variant = variantService.findVariantByID(item.getProductVariantID());
            if (variant == null)
                return Result.failed("Product variant was not found.");

            if (item.getQuantity() > variant.getQuantity())
                return Result.failed("Insufficient stock for product variant");
        }

        return Result.successful("Order items are valid.");
    }

    private Result saveOrderItemsAndDeductStock(LinkedList<OrderItem> items) {

        if (items.isEmpty())
            return Result.failed("An order must have at least one item.");

        int orderID = items.getFirst().getOrderID();

        Result result = orderItemService.addItems(orderID, items);
        if (result.getState() == ResultState.FAILED)
            return result;

        for (OrderItem item : items) {

            ProductVariant variant = variantService.findVariantByID(item.getProductVariantID());
            variant.setQuantity(variant.getQuantity() - item.getQuantity());
        }

        return Result.successful("Order items saved successfully.");
    }

    private Result updateTimestamp(Order order, String value) {

        if (! orderValidator.validateField(value, util.list.RegexList.timestamp))
            return Result.failed("Invalid timestamp.");

        order.setTimestamp(value);
        return Result.successful("Order timestamp updated successfully.");
    }

    private Result updateUserID(Order order, String value) {

        if (! orderValidator.validateInteger(value))
            return Result.failed("Invalid user id.");

        int userID = Integer.parseInt(value);
        if (! orderValidator.validateField(userID))
            return Result.failed("Invalid user id.");

        if (userService.findUserByID(userID) == null)
            return Result.failed("Order user was not found.");

        order.setUserID(userID);

        return Result.successful("Order user updated successfully.");
    }
}


