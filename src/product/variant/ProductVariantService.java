package product.variant;

import product.ProductService;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.attribute.ProductVariantAttributeService;
import product.variant.combination.ProductVariantCombination;
import product.variant.combination.ProductVariantCombinationService;
import product.variant.value.ProductVariantValue;
import product.variant.value.ProductVariantValueService;
import order.item.OrderItemService;

import util.input.create.CreateProductVariantData;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.service.BaseService;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class ProductVariantService extends BaseService<ProductVariant, CreateProductVariantData, UpdateFieldData> {

    private final ProductVariantRepository variantRepository;
    private final ProductVariantValidator variantValidator;
    private final ProductVariantCombinationService variantCombinationService;
    private final ProductVariantAttributeService attributeService;
    private final ProductVariantValueService valueService;
    private final ProductService productService;
    private final OrderItemService orderItemService;

    public ProductVariantService(ProductVariantRepository variantRepository, ProductVariantValidator variantValidator, ProductVariantCombinationService variantCombinationService, ProductVariantAttributeService attributeService, ProductVariantValueService valueService, ProductService productService, OrderItemService orderItemService) {

        super(variantRepository, variantValidator);

        this.variantRepository = variantRepository;
        this.variantValidator = variantValidator;
        this.variantCombinationService = variantCombinationService;
        this.attributeService = attributeService;
        this.valueService = valueService;
        this.productService = productService;
        this.orderItemService = orderItemService;
    }

    @Override
    protected ProductVariant createInstance(CreateProductVariantData data) {
        return data.getVariant();
    }

    @Override
    protected Result validateRelatedReferences(ProductVariant variant, CreateProductVariantData data) {

        if (data.getCombinations() == null)
            return Result.failed("Product variant combinations are required.");

        if (productService.findProductByID(variant.getProductID()) == null)
            return Result.failed("Product was not found.");

        return validateVariantCombinations(variant, data.getCombinations());
    }

    @Override
    protected Result addRelatedInformation(ProductVariant variant, CreateProductVariantData data) {

        return variantCombinationService.createCombinations(data.getCombinations());
    }

    @Override
    protected Result deleteRelatedInformation(ProductVariant variant) {

        variantCombinationService.removeVariant(variant.getID());
        orderItemService.removeProductVariant(variant.getID());
        return Result.successful("Product variant combinations deleted.");
    }

    @Override
    protected Result updateInstance(ProductVariant variant, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "product id" -> updateProductVariantProductID(variant, changes.getValue());
            case "quantity" -> updateProductVariantQuantity(variant, changes.getValue());

            default -> Result.failed("Unknown product variant field.");
        };
    }

    public void deleteProductVariants(int productID) {

        LinkedList<ProductVariant> variants = variantRepository.findVariants(productID);
        if (variants == null)
            return;

        variants.forEach(variant -> delete(variant.getID()));
    }

    public ProductVariant findVariantByID(int variantID) {
        return variantRepository.findByID(variantID);
    }

    public LinkedList<ProductVariant> findVariants(int productID) {
        return variantRepository.findVariants(productID);
    }

    public LinkedList<ProductVariantCombination> findCombinations(int variantID) {
        return variantCombinationService.findVariantCombinations(variantID);
    }

    public ProductVariantAttribute findAttribute(int attributeID) {
        return attributeService.findAttributeByID(attributeID);
    }

    public ProductVariantValue findValue(int valueID) {
        return valueService.findValueByID(valueID);
    }

    private Result validateVariantCombinations(ProductVariant variant, LinkedList<ProductVariantCombination> combinations) {

        Set<Integer> attributeIDs = new HashSet<>();

        for (ProductVariantCombination combination : combinations) {

            if (! variantCombinationService.isValidCombination(combination) || combination.getVariantID() != variant.getID())
                return Result.failed("Invalid product variant combination data.");

            if (attributeService.findAttributeByID(combination.getAttributeID()) == null)
                return Result.failed("Variant attribute was not found.");

            if (valueService.findValueByID(combination.getValueID()) == null)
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

        if (productService.findProductByID(productID) == null)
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
