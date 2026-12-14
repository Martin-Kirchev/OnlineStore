package payment;

import util.validator.BaseValidator;
import util.list.RegexList;

public class PaymentValidator extends BaseValidator<Payment> {

    @Override
    public boolean validate(Payment payment) {

        return isNotNull(payment) &&
                validateField(payment.getId()) &&
                validateField(payment.getType(), RegexList.paymentType) &&
                validateField(payment.getStatus(), RegexList.paymentStatus) &&
                validateField(payment.getPrice());
    }
}
