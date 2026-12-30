package util.input.create;

import java.util.LinkedList;

public class CreateProductVariantData {

    private final String productName;
    private final int quantity;
    private final LinkedList<CreateProductVariantCombinationData> combinations;

    public CreateProductVariantData(
            String productName,
            int quantity,
            LinkedList<CreateProductVariantCombinationData> combinations
    ) {
        this.productName = productName;
        this.quantity = quantity;
        this.combinations = combinations;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public LinkedList<CreateProductVariantCombinationData> getCombinations() {
        return combinations;
    }
}
