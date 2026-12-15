package order;

import order.item.OrderItem;
import order.item.OrderItemRepository;
import payment.Payment;
import payment.PaymentRepository;
import payment.PaymentValidator;
import product.variant.ProductVariant;
import product.variant.ProductVariantRepository;
import user.User;
import user.UserRepository;
import util.result.Result;
import util.result.ResultState;

import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;


public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductVariantRepository variantRepository;
    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentValidator paymentValidator;
    private final OrderValidator orderValidator;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository, ProductVariantRepository variantRepository, UserRepository userRepository, PaymentRepository paymentRepository, OrderValidator orderValidator, PaymentValidator paymentValidator) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.variantRepository = variantRepository;
        this.userRepository = userRepository;
        this.paymentRepository = paymentRepository;
        this.orderValidator = orderValidator;
        this.paymentValidator = paymentValidator;
    }


    public Result createOrder(Order order, Payment payment, LinkedList<OrderItem> items) {

        if (! orderValidator.validate(order))
            return Result.failed("Invalid order data.");

        if (items == null)
            return Result.failed("Order items are required.");

        if (!paymentValidator.validate(payment) || paymentRepository.findByID(payment.getID()) != null)
            return Result.failed("Invalid or duplicate payment data.");

        if (userRepository.findByID(order.getUserID()) == null)
            return Result.failed("Order user was not found.");

        Result itemValidation = validateOrderItems(order, items);
        if (itemValidation.getState() == ResultState.FAILED)
            return itemValidation;

        order.setPaymentID(payment.getID());
        paymentRepository.add(payment);
        orderRepository.add(order);
        saveOrderItemsAndDeductStock(items);

        return Result.successful("Order created successfully.");
    }

    public Result deleteOrder(int orderID) {

        Order order = orderRepository.findByID(orderID);
        if (order == null)
            return Result.failed("Order doesn't exist.");

        orderItemRepository.removeOrderID(orderID);
        orderRepository.remove(order);
        paymentRepository.remove(paymentRepository.findByID(order.getPaymentID()));

        return Result.successful("Order deleted successfully.");
    }

    public Result viewOrder(int orderID) {

        Order order = orderRepository.findByID(orderID);
        if (order == null)
            return Result.failed("Order was not found.");

        User user = userRepository.findByID(order.getUserID());
        Payment payment = paymentRepository.findByID(order.getPaymentID());

        StringBuilder view = new StringBuilder(order.toString());
        
        view.append(String.format("User: %s %s\n", user.getFirstName(), user.getLastName()));
        view.append(String.format("Payment: %s\n Items:\n", payment));

        for (OrderItem item : orderItemRepository.findOrderItems(orderID)) {

            ProductVariant variant = variantRepository.findByID(item.getProductVariantID());
            view.append(String.format("- %s, ordered quantity %d\n", variant, item.getQuantity()));
        }

        return Result.successful("Order details loaded.", view.toString());
    }

    private Result validateOrderItems(Order order, LinkedList<OrderItem> items) {

        Set<Integer> productVariantIDs = new HashSet<>();

        for (OrderItem item : items) {

            if (item == null || item.getOrderID() != order.getID() || !orderValidator.validateField(item.getQuantity()))
                return Result.failed("Invalid order item data.");

            ProductVariant variant = variantRepository.findByID(item.getProductVariantID());
            if (variant == null)
                return Result.failed("Product variant was not found.");

            if (item.getQuantity() > variant.getQuantity())
                return Result.failed("Insufficient stock for product variant");

            if (!productVariantIDs.add(item.getProductVariantID()))
                return Result.failed("A product variant can only appear once in an order.");
        }

        return Result.successful("");
    }

    private void saveOrderItemsAndDeductStock(LinkedList<OrderItem> items) {

        for (OrderItem item : items) {

            ProductVariant variant = variantRepository.findByID(item.getProductVariantID());
            variant.setQuantity(variant.getQuantity() - item.getQuantity());

            orderItemRepository.add(item);
        }
    }



}


