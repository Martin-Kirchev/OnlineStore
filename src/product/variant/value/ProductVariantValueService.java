package product.variant.value;

import product.variant.combination.ProductVariantCombinationService;

import util.list.RegexList;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.service.BaseService;

public class ProductVariantValueService extends BaseService<ProductVariantValue, ProductVariantValue, UpdateFieldData> {

    private final ProductVariantValueRepository valueRepository;
    private final ProductVariantValueValidator valueValidator;
    private final ProductVariantCombinationService variantCombinationService;

    public ProductVariantValueService(ProductVariantValueRepository valueRepository, ProductVariantValueValidator valueValidator, ProductVariantCombinationService variantCombinationService) {

        super(valueRepository, valueValidator);

        this.valueRepository = valueRepository;
        this.valueValidator = valueValidator;
        this.variantCombinationService = variantCombinationService;
    }

    public Result viewValue(int valueID) {

        ProductVariantValue value = findValueByID(valueID);
        if (value == null)
            return Result.failed("Variant value was not found.");

        return Result.successful("Variant value loaded.", value.toString());
    }

    @Override
    protected ProductVariantValue createInstance(ProductVariantValue data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(ProductVariantValue value, ProductVariantValue data) {
        return Result.successful("Variant value references are valid.");
    }

    @Override
    protected Result addRelatedInformation(ProductVariantValue value, ProductVariantValue data) {
        return Result.successful("Variant value created successfully.");
    }

    @Override
    protected Result deleteRelatedInformation(ProductVariantValue value) {

        variantCombinationService.removeValue(value.getID());
        return Result.successful("Variant value combinations deleted.");
    }

    @Override
    protected Result updateInstance(ProductVariantValue variantValue, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "name" -> updateVariantValueName(variantValue, changes.getValue());

            default -> Result.failed("Unknown variant value field.");
        };
    }

    public ProductVariantValue findValueByID(int valueID) {
        return valueRepository.findByID(valueID);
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
