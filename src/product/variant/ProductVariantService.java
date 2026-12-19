package product.variant;

import product.ProductRepository;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.attribute.ProductVariantAttributeRepository;
import product.variant.combination.ProductVariantCombination;
import product.variant.combination.ProductVariantCombinationRepository;
import product.variant.value.ProductVariantValue;
import product.variant.value.ProductVariantValueRepository;

import util.result.Result;
import util.result.ResultState;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class ProductVariantService {

    private final ProductRepository productRepository;
    private final ProductVariantRepository variantRepository;
    private final ProductVariantCombinationRepository variantCombinationsRepository;
    private final ProductVariantAttributeRepository attributeRepository;
    private final ProductVariantValueRepository valueRepository;
    private final ProductVariantValidator variantValidator;

    public ProductVariantService(ProductRepository productRepository, ProductVariantRepository variantRepository, ProductVariantCombinationRepository variantCombinationsRepository, ProductVariantAttributeRepository attributeRepository, ProductVariantValueRepository valueRepository, ProductVariantValidator variantValidator) {
        this.productRepository = productRepository;
        this.variantRepository = variantRepository;
        this.variantCombinationsRepository = variantCombinationsRepository;
        this.attributeRepository = attributeRepository;
        this.valueRepository = valueRepository;
        this.variantValidator = variantValidator;
    }

    public Result createProductVariant(ProductVariant variant, LinkedList<ProductVariantCombination> combinations) {

        if (! variantValidator.validate(variant))
            return Result.failed("Invalid product variant data.");

        if (combinations == null)
            return Result.failed("Product variant combinations are required.");

        if (productRepository.findByID(variant.getProductID()) == null)
            return Result.failed("Product was not found.");

        Result combinationValidation = validateVariantCombinations(variant, combinations);
        if (combinationValidation.getState() == ResultState.FAILED)
            return combinationValidation;

        variantRepository.add(variant);
        combinations.forEach(variantCombinationsRepository::add);

        return Result.successful("Product variant created successfully.");
    }

    public Result deleteProductVariant(int variantID) {

        ProductVariant variant = variantRepository.findByID(variantID);
        if (variant == null)
            return Result.failed("Product variant doesn't exist.");

        variantRepository.remove(variant);
        variantCombinationsRepository.removeVariant(variantID);

        return Result.successful("Product variant deleted successfully.");
    }

    public Result updateProductVariant(int variantID, String field, String value) {

        ProductVariant variant = variantRepository.findByID(variantID);
        if (variant == null)
            return Result.failed("Product variant was not found.");

        return switch (field) {

            case "product id" -> updateProductVariantProductID(variant, value);
            case "quantity" -> updateProductVariantQuantity(variant, value);

            default -> Result.failed("Unknown product variant field.");
        };
    }

    private Result validateVariantCombinations(ProductVariant variant, LinkedList<ProductVariantCombination> combinations) {

        Set<Integer> attributeIDs = new HashSet<>();

        for (ProductVariantCombination combination : combinations) {

            if (combination == null || combination.getVariantID() != variant.getID())
                return Result.failed("Invalid product variant combination data.");

            if (attributeRepository.findByID(combination.getAttributeID()) == null)
                return Result.failed("Variant attribute was not found.");

            if (valueRepository.findByID(combination.getValueID()) == null)
                return Result.failed("Variant value was not found.");

            if (! attributeIDs.add(combination.getAttributeID()))
                return Result.failed("A variant can only have one value for each attribute.");
        }

        return Result.successful("Product variant combinations are valid.");
    }

    private Result updateProductVariantProductID(ProductVariant variant, String value) {

        if (! variantValidator.validateInteger(value))
            return Result.failed("Invalid product id.");

        int productID = Integer.parseInt(value);
        if (! variantValidator.validateField(productID))
            return Result.failed("Invalid product id.");

        if (productRepository.findByID(productID) == null)
            return Result.failed("Product was not found.");

        variant.setProductID(productID);
        return Result.successful("Product id updated successfully.");
    }

    private Result updateProductVariantQuantity(ProductVariant variant, String value) {

        if (! variantValidator.validateInteger(value))
            return Result.failed("Invalid quantity.");

        int quantity = Integer.parseInt(value);
        if (quantity <= 0)
            return Result.failed("Invalid quantity.");

        variant.setQuantity(quantity);
        return Result.successful("Quantity updated successfully.");
    }
}
