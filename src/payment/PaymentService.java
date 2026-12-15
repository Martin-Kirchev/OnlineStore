package payment;

import util.list.RegexList;
import util.result.Result;


public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentValidator paymentValidator;

    public PaymentService(PaymentRepository paymentRepository, PaymentValidator paymentValidator) {

        this.paymentRepository = paymentRepository;
        this.paymentValidator = paymentValidator;
    }

    public Result updatePayment(int paymentID, String field, String value) {

        Payment payment = paymentRepository.findByID(paymentID);
        if (payment == null)
            return Result.failed("Payment was not found.");

        return switch (field) {
            case "type" -> updatePaymentType(payment, value);
            case "status" -> updatePaymentStatus(payment, value);
            case "price" -> updatePaymentPrice(payment, value);
            default -> Result.failed("Unknown payment field.");
        };
    }

    private Result updatePaymentType(Payment payment, String value) {

        if (! paymentValidator.validateField(value, RegexList.paymentType))
            return Result.failed("Invalid payment type.");

        payment.setType(value);
        return Result.successful("Payment type updated successfully.");
    }

    private Result updatePaymentStatus(Payment payment, String value) {

        if (! paymentValidator.validateField(value, RegexList.paymentStatus))
            return Result.failed("Invalid payment status.");

        payment.setStatus(value);
        return Result.successful("Payment status updated successfully.");
    }

    private Result updatePaymentPrice(Payment payment, String value) {

        if (! paymentValidator.validateDouble(value))
            return Result.failed("Invalid payment price.");

        double price = Double.parseDouble(value);
        if (! paymentValidator.validateField(price))
            return Result.failed("Invalid payment price.");

        payment.setPrice(price);
        return Result.successful("Payment price updated successfully.");
    }

}


