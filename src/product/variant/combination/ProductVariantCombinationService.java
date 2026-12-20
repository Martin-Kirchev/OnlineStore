package product.variant.combination;

import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;
import util.result.Result;

public class ProductVariantCombinationService {

    private final ProductVariantCombinationRepository combinationRepository;
    private final ProductVariantCombinationValidator combinationValidator;

    public ProductVariantCombinationService(ProductVariantCombinationRepository combinationRepository, ProductVariantCombinationValidator combinationValidator) {
        this.combinationRepository = combinationRepository;
        this.combinationValidator = combinationValidator;
    }

    public Result add(ProductVariantCombination combination) {
        if (! combinationValidator.validate(combination))
            return Result.failed("Variant combination is invalid.");

        LinkedList<ProductVariantCombination> existingCombinations = findVariantCombinations(combination.getVariantID());
        if (existingCombinations != null && existingCombinations.stream().anyMatch(existing ->
                existing.getAttributeID() == combination.getAttributeID()))
            return Result.failed("A variant can only have one value for each attribute.");

        combinationRepository.add(combination);
        return Result.successful("Variant combination added successfully.");
    }

    public Result createCombinations(LinkedList<ProductVariantCombination> combinations) {
        if (combinations == null || combinations.stream().anyMatch(combination -> ! combinationValidator.validate(combination)))
            return Result.failed("Variant combinations are invalid.");

        Set<Integer> attributeIDs = new HashSet<>();
        for (ProductVariantCombination combination : combinations) {
            if (! attributeIDs.add(combination.getAttributeID()))
                return Result.failed("A variant can only have one value for each attribute.");

            LinkedList<ProductVariantCombination> existingCombinations = findVariantCombinations(combination.getVariantID());
            if (existingCombinations != null && existingCombinations.stream().anyMatch(existing ->
                    existing.getAttributeID() == combination.getAttributeID()))
                return Result.failed("A variant combination for this attribute already exists.");
        }

        combinations.forEach(combinationRepository::add);
        return Result.successful("Variant combinations added successfully.");
    }

    public boolean isValidCombination(ProductVariantCombination combination) {
        return combinationValidator.validate(combination);
    }

    public Result remove(ProductVariantCombination combination) {
        if (! combinationValidator.validate(combination))
            return Result.failed("Variant combination is invalid.");

        if (! combinationRepository.removeCombination(combination))
            return Result.failed("Variant combination was not found.");

        return Result.successful("Variant combination removed successfully.");
    }

    public LinkedList<ProductVariantCombination> findVariantCombinations(int variantID) {
        if (! combinationValidator.validateField(variantID))
            return null;

        return combinationRepository.findVariantCombinations(variantID);
    }

    public void removeVariant(int variantID) {
        if (combinationValidator.validateField(variantID))
            combinationRepository.removeVariant(variantID);
    }

    public void removeAttribute(int attributeID) {
        if (combinationValidator.validateField(attributeID))
            combinationRepository.removeAttribute(attributeID);
    }

    public void removeValue(int valueID) {
        if (combinationValidator.validateField(valueID))
            combinationRepository.removeValue(valueID);
    }
}
