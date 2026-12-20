package product;

import category.CategoryService;
import product.price.ProductPrice;
import product.price.ProductPriceService;
import product.price.ProductPriceValidator;
import product.review.ProductReviewService;
import product.variant.ProductVariant;
import product.variant.ProductVariantService;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.combination.ProductVariantCombination;
import product.variant.value.ProductVariantValue;
import util.list.RegexList;
import util.result.Result;
import util.result.ResultState;
import util.input.create.CreateProductData;
import util.input.update.UpdateFieldData;
import util.service.BaseService;
import java.util.LinkedList;

public class ProductService extends BaseService<Product, CreateProductData, UpdateFieldData> {

    private final ProductRepository productRepository;
    private final ProductValidator productValidator;
    private final ProductPriceValidator priceValidator;
    private final ProductPriceService priceService;
    private final ProductReviewService reviewService;
    private final ProductVariantService variantService;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, ProductValidator productValidator, ProductPriceValidator priceValidator, ProductPriceService priceService, ProductReviewService reviewService, ProductVariantService variantService, CategoryService categoryService) {

        super(productRepository, productValidator);

        this.productRepository = productRepository;
        this.productValidator = productValidator;
        this.priceValidator = priceValidator;
        this.priceService = priceService;
        this.reviewService = reviewService;
        this.variantService = variantService;
        this.categoryService = categoryService;
    }

    public Result viewProduct(int productID) {

        Product product = productRepository.findByID(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        ProductPrice price = priceService.findCurrentPrice(productID);

        StringBuilder view = new StringBuilder(product.toString());

        view.append(String.format("Current price: %s\n Variants:\n", price.getPrice()));

        appendProductVariants(view, productID);

        return Result.successful("Product details loaded.", view.toString());
    }

    @Override
    protected Product createInstance(CreateProductData data) {
        return data.getProduct();
    }

    @Override
    protected Result validateRelatedReferences(Product product, CreateProductData data) {

        if (! priceValidator.validate(data.getInitialPrice()))
            return Result.failed("Invalid product price data.");

        return Result.successful("Product price is valid.");
    }

    @Override
    protected Result addRelatedInformation(Product product, CreateProductData data) {

        ProductPrice price = data.getInitialPrice();

        Result result = priceService.create(price);
        if (result.getState() == ResultState.FAILED)
            return result;

        return Result.successful("Initial product price added successfully.");
    }

    @Override
    protected Result deleteRelatedInformation(Product product) {

        int productID = product.getID();

        priceService.removeProductPrices(productID);
        reviewService.removeProductReviews(productID);
        categoryService.removeProductLinks(productID);
        variantService.deleteProductVariants(productID);

        return Result.successful("Product related information deleted.");
    }

    @Override
    protected Result updateInstance(Product product, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "name" -> updateProductName(product, changes.getValue());
            case "description" -> updateProductDescription(product, changes.getValue());

            default -> Result.failed("Unknown product field.");
        };
    }

    public Product findProductByID(int productID) {
        return productRepository.findByID(productID);
    }

    private void appendProductVariants(StringBuilder view, int productID) {

        LinkedList<ProductVariant> variants = variantService.findVariants(productID);

        if (variants != null)
            for (ProductVariant variant : variants) {

                view.append(String.format("- %s\n", variant));
                appendVariantCombinations(view, variant);
            }
    }

    private void appendVariantCombinations(StringBuilder view, ProductVariant variant) {

        LinkedList<ProductVariantCombination> combinations = variantService.findCombinations(variant.getID());
        if (combinations == null)
            return;

        for (ProductVariantCombination combination : combinations) {

            ProductVariantAttribute attribute = variantService.findAttribute(combination.getAttributeID());
            ProductVariantValue value = variantService.findValue(combination.getValueID());

            if (attribute != null && value != null)
                view.append(String.format("  - %s: %s\n", attribute.getName(), value.getName()));
        }
    }

    private Result updateProductName(Product product, String value) {

        if (! productValidator.validateField(value, RegexList.productName))
            return Result.failed("Invalid name.");

        Product productWithName = productRepository.findByName(value);
        if (productWithName != null && productWithName != product)
            return Result.failed("Name is not unique");

        product.setName(value);
        return Result.successful("Name updated successfully.");
    }

    private Result updateProductDescription(Product product, String value) {

        if (! productValidator.validateField(value, RegexList.productDescription))
            return Result.failed("Invalid description.");

        product.setDescription(value);
        return Result.successful("Description updated successfully.");
    }

}
