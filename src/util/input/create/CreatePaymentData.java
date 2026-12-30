package util.input.create;

public class CreatePaymentData {

    private final String type;
    private final double price;

    public CreatePaymentData(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }
}
