package product.variant.combinations;

import java.util.LinkedList;

public class ProductVariantCombinationsRepository {

    private final LinkedList<ProductVariantCombination> repository = new LinkedList<>();

    public boolean add(ProductVariantCombination combination) {
        return repository.add(combination);
    }

    public boolean remove(int variantID, int attributeID, int valueID) {
        return repository.removeIf(combination -> combination.getVariantID() == variantID &&
                                                                            combination.getAttributeID() == attributeID &&
                                                                            combination.getValueID() == valueID);
    }

    public boolean removeVariant(int variantID) {
        return repository.removeIf(combination -> combination.getVariantID() == variantID);
    }

    public boolean removeAttribute(int attributeID) {
        return repository.removeIf(combination ->  combination.getAttributeID() == attributeID);
    }

    public boolean removeValue(int valueID) {
        return repository.removeIf(combination ->  combination.getValueID() == valueID);
    }

    public boolean isUnique(ProductVariantCombination combination) {

        return repository.stream()
                            .filter(c -> c.getVariantID() == combination.getVariantID() &&
                                                                c.getAttributeID() == combination.getAttributeID())
                            .findAny()
                            .isEmpty();
    }


}
