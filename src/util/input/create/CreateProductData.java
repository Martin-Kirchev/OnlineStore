package util.input.create;

public class CreateProductData {

    private final String name;
    private final String description;
    private final double initialPrice;

    public CreateProductData(String name, String description, double initialPrice) {
        this.name = name;
        this.description = description;
        this.initialPrice = initialPrice;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getInitialPrice() {
        return initialPrice;
    }
}
