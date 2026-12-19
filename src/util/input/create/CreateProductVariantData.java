package util.input.create;

import product.variant.ProductVariant;
import product.variant.combination.ProductVariantCombination;

import java.util.LinkedList;

public class CreateProductVariantData {

    private final ProductVariant variant;
    private final LinkedList<ProductVariantCombination> combinations;

    public CreateProductVariantData(ProductVariant variant, LinkedList<ProductVariantCombination> combinations) {
        this.variant = variant;
        this.combinations = combinations;
    }

    public ProductVariant getVariant() {
        return variant;
    }

    public LinkedList<ProductVariantCombination> getCombinations() {
        return combinations;
    }
}
