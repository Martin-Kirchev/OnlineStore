package product.variant.value;

import product.variant.combination.ProductVariantCombinationRepository;

import util.list.RegexList;
import util.result.Result;

public class ProductVariantValueService {

    private final ProductVariantValueRepository valueRepository;
    private final ProductVariantCombinationRepository variantCombinationsRepository;
    private final ProductVariantValueValidator valueValidator;

    public ProductVariantValueService(ProductVariantValueRepository valueRepository, ProductVariantCombinationRepository variantCombinationsRepository, ProductVariantValueValidator valueValidator) {
        this.valueRepository = valueRepository;
        this.variantCombinationsRepository = variantCombinationsRepository;
        this.valueValidator = valueValidator;
    }

    public Result createProductVariantValue(ProductVariantValue value) {

        if (! valueValidator.validate(value))
            return Result.failed("Invalid variant value data.");

        if (! valueRepository.isUnique(value))
            return Result.failed("A variant value with this name already exists.");

        valueRepository.add(value);
        return Result.successful("Variant value created successfully.");
    }

    public Result deleteProductVariantValue(int valueID) {

        ProductVariantValue value = valueRepository.findByID(valueID);
        if (value == null)
            return Result.failed("Variant value doesn't exist.");

        valueRepository.remove(value);
        variantCombinationsRepository.removeValue(valueID);

        return Result.successful("Variant value deleted successfully.");
    }

    public Result updateProductVariantValue(int valueID, String field, String value) {

        ProductVariantValue variantValue = valueRepository.findByID(valueID);
        if (variantValue == null)
            return Result.failed("Variant value was not found.");

        return switch (field) {

            case "name" -> updateVariantValueName(variantValue, value);

            default -> Result.failed("Unknown variant value field.");
        };
    }

    private Result updateVariantValueName(ProductVariantValue variantValue, String value) {

        if (! valueValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        ProductVariantValue valueWithName = valueRepository.findByName(value);
        if (valueWithName != null && valueWithName != variantValue)
            return Result.failed("Name is not unique.");

        variantValue.setName(value);
        return Result.successful("Name updated successfully.");
    }
}
