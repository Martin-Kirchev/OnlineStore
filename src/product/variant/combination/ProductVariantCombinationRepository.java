package product.variant.combination;

import util.repository.Repository;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class ProductVariantCombinationRepository implements Repository<ProductVariantCombination> {

    private final LinkedList<ProductVariantCombination> repository = new LinkedList<>();

    public void add(ProductVariantCombination combination) {
        repository.add(combination);
    }

    public void remove(ProductVariantCombination combination) {
        repository.remove(combination);
    }

    public boolean removeCombination(ProductVariantCombination combination) {
        return repository.removeIf(existing -> existing.getVariantID() == combination.getVariantID() &&
                                                existing.getAttributeID() == combination.getAttributeID() &&
                                                existing.getValueID() == combination.getValueID());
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

    public LinkedList<ProductVariantCombination> findVariantCombinations(int variantID) {

        LinkedList<ProductVariantCombination> combinations = repository.stream()
                                                                        .filter(combination -> combination.getVariantID() == variantID)
                                                                        .collect(Collectors.toCollection(LinkedList::new));

        return combinations.isEmpty() ? null : combinations;
    }

}
