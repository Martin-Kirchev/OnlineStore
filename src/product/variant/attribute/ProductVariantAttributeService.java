package product.variant.attribute;

import product.variant.combination.ProductVariantCombinationRepository;

import util.list.RegexList;
import util.result.Result;

public class ProductVariantAttributeService {

    private final ProductVariantAttributeRepository attributeRepository;
    private final ProductVariantCombinationRepository variantCombinationsRepository;
    private final ProductVariantAttributeValidator attributeValidator;

    public ProductVariantAttributeService(ProductVariantAttributeRepository attributeRepository, ProductVariantCombinationRepository variantCombinationsRepository, ProductVariantAttributeValidator attributeValidator) {
        this.attributeRepository = attributeRepository;
        this.variantCombinationsRepository = variantCombinationsRepository;
        this.attributeValidator = attributeValidator;
    }

    public Result createProductVariantAttribute(ProductVariantAttribute attribute) {

        if (! attributeValidator.validate(attribute))
            return Result.failed("Invalid attribute data.");

        if (! attributeRepository.isUnique(attribute))
            return Result.failed("An attribute with this name already exists.");

        attributeRepository.add(attribute);

        return Result.successful("Attribute created successfully.");
    }

    public Result deleteProductVariantAttribute(int attributeID) {

        ProductVariantAttribute attribute = attributeRepository.findByID(attributeID);
        if (attribute == null)
            return Result.failed("Attribute doesn't exist.");

        attributeRepository.remove(attribute);
        variantCombinationsRepository.removeAttribute(attributeID);

        return Result.successful("Account deleted successfully.");
    }

    public Result updateProductVariantAttribute(int attributeID, String field, String value) {

        ProductVariantAttribute attribute = attributeRepository.findByID(attributeID);
        if (attribute == null)
            return Result.failed("Attribute was not found.");

        return switch (field) {

            case "name" -> updateAttributedName(attribute, value);

            default -> Result.failed("Unknown attribute field.");
        };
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
