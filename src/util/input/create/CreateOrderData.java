package util.input.create;

import java.util.LinkedList;

public class CreateOrderData {

    private final int userID;
    private final CreatePaymentData payment;
    private final LinkedList<CreateOrderItemData> items;

    public CreateOrderData(
            int userID,
            CreatePaymentData payment,
            LinkedList<CreateOrderItemData> items
    ) {
        this.userID = userID;
        this.payment = payment;
        this.items = items;
    }

    public int getUserID() {
        return userID;
    }

    public CreatePaymentData getPayment() {
        return payment;
    }

    public LinkedList<CreateOrderItemData> getItems() {
        return items;
    }
}
