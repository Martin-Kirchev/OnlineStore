package product.variant.attribute;

import product.variant.combination.ProductVariantCombinationService;

import util.list.RegexList;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.service.BaseService;

public class ProductVariantAttributeService extends BaseService<ProductVariantAttribute, ProductVariantAttribute, UpdateFieldData> {

    private final ProductVariantAttributeRepository attributeRepository;
    private final ProductVariantAttributeValidator attributeValidator;
    private final ProductVariantCombinationService variantCombinationService;

    public ProductVariantAttributeService(ProductVariantAttributeRepository attributeRepository, ProductVariantAttributeValidator attributeValidator, ProductVariantCombinationService variantCombinationService) {

        super(attributeRepository, attributeValidator);

        this.attributeRepository = attributeRepository;
        this.attributeValidator = attributeValidator;
        this.variantCombinationService = variantCombinationService;
    }

    public Result viewAttribute(int attributeID) {

        ProductVariantAttribute attribute = findAttributeByID(attributeID);
        if (attribute == null)
            return Result.failed("Variant attribute was not found.");

        return Result.successful("Variant attribute loaded.", attribute.toString());
    }

    @Override
    protected ProductVariantAttribute createInstance(ProductVariantAttribute data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(ProductVariantAttribute attribute, ProductVariantAttribute data) {
        return Result.successful("Attribute references are valid.");
    }

    @Override
    protected Result addRelatedInformation(ProductVariantAttribute attribute, ProductVariantAttribute data) {
        return Result.successful("Attribute created successfully.");
    }

    @Override
    protected Result deleteRelatedInformation(ProductVariantAttribute attribute) {

        variantCombinationService.removeAttribute(attribute.getID());
        return Result.successful("Attribute combinations deleted.");
    }

    @Override
    protected Result updateInstance(ProductVariantAttribute attribute, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "name" -> updateAttributedName(attribute, changes.getValue());

            default -> Result.failed("Unknown attribute field.");
        };
    }

    public ProductVariantAttribute findAttributeByID(int attributeID) {
        return attributeRepository.findByID(attributeID);
    }

    private Result updateAttributedName(ProductVariantAttribute attribute, String value) {

        if (! attributeValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        ProductVariantAttribute attributeWithName = attributeRepository.findByName(value);
        if (attributeWithName != null && attributeWithName != attribute)
            return Result.failed("Name is not unique");

        attribute.setName(value);
        return Result.successful("Name updated successfully.");
    }
}
