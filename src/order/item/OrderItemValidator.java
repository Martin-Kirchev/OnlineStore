package order.item;

import util.validator.BaseValidator;

public class OrderItemValidator extends BaseValidator<OrderItem> {

    @Override
    public boolean validate(OrderItem item) {

        return isNotNull(item) &&
                validateField(item.getQuantity());
    }

}
