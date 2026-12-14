package product.variant.combination;

import util.repository.Repository;

import java.util.LinkedList;

public class ProductVariantCombinationRepository implements Repository<ProductVariantCombination> {

    private final LinkedList<ProductVariantCombination> repository = new LinkedList<>();

    public void add(ProductVariantCombination combination) {
        repository.add(combination);
    }

    public void remove(ProductVariantCombination combination) {
        repository.remove(combination);
    }

    public void removeVariant(int variantID) {
        repository.removeIf(combination -> combination.getVariantID() == variantID);
    }

    public void removeAttribute(int attributeID) {
        repository.removeIf(combination ->  combination.getAttributeID() == attributeID);
    }

    public void removeValue(int valueID) {
        repository.removeIf(combination ->  combination.getValueID() == valueID);
    }

    public boolean isUnique(ProductVariantCombination combination) {

        return repository.stream()
                            .filter(c -> c.getVariantID() == combination.getVariantID() &&
                                                                c.getAttributeID() == combination.getAttributeID())
                            .findAny()
                            .isEmpty();
    }


}
