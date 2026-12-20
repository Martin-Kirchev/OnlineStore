package payment;

import util.list.RegexList;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.service.BaseService;


public class PaymentService extends BaseService<Payment, Payment, UpdateFieldData> {

    private final PaymentRepository paymentRepository;
    private final PaymentValidator paymentValidator;

    public PaymentService(PaymentRepository paymentRepository, PaymentValidator paymentValidator) {

        super(paymentRepository, paymentValidator);
        this.paymentRepository = paymentRepository;
        this.paymentValidator = paymentValidator;
    }

    @Override
    protected Payment createInstance(Payment data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(Payment payment, Payment data) {
        return Result.successful("Payment references are valid.");
    }

    @Override
    protected Result addRelatedInformation(Payment payment, Payment data) {
        return Result.successful("Payment created successfully.");
    }

    @Override
    protected Result deleteRelatedInformation(Payment payment) {
        return Result.successful("Payment has no related records.");
    }

    @Override
    protected Result updateInstance(Payment payment, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "type" -> updatePaymentType(payment, changes.getValue());
            case "status" -> updatePaymentStatus(payment, changes.getValue());
            case "price" -> updatePaymentPrice(payment, changes.getValue());

            default -> Result.failed("Unknown payment field.");
        };
    }

    public Payment findPaymentByID(int paymentID) {
        return paymentRepository.findByID(paymentID);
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


