package order;

import util.validator.BaseValidator;
import util.list.RegexList;

public class OrderValidator extends BaseValidator<Order> {

    @Override
    public boolean validate(Order order) {

        return isNotNull(order) &&
                validateField(order.getTimestamp(), RegexList.timestamp);
    }

}
