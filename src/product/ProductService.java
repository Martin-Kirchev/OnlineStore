package product;

import category.CategoryRepository;
import product.price.ProductPrice;
import product.price.ProductPriceRepository;
import product.price.ProductPriceValidator;
import product.review.ProductReviewRepository;
import product.variant.ProductVariant;
import product.variant.ProductVariantRepository;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.attribute.ProductVariantAttributeRepository;
import product.variant.combination.ProductVariantCombination;
import product.variant.combination.ProductVariantCombinationRepository;
import product.variant.value.ProductVariantValue;
import product.variant.value.ProductVariantValueRepository;
import util.list.RegexList;
import util.result.Result;
import java.util.LinkedList;

public class ProductService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ProductPriceRepository priceRepository;
    private final ProductReviewRepository reviewRepository;
    private final ProductVariantRepository variantRepository;
    private final ProductVariantAttributeRepository attributeRepository;
    private final ProductVariantCombinationRepository variantCombinationsRepository;
    private final ProductVariantValueRepository valueRepository;
    private final ProductValidator productValidator;
    private final ProductPriceValidator priceValidator;

    public ProductService(CategoryRepository categoryRepository, ProductRepository productRepository, ProductPriceRepository priceRepository, ProductReviewRepository reviewRepository, ProductVariantRepository variantRepository, ProductVariantAttributeRepository attributeRepository, ProductVariantCombinationRepository variantCombinationsRepository, ProductVariantValueRepository valueRepository, ProductValidator productValidator, ProductPriceValidator priceValidator) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.priceRepository = priceRepository;
        this.reviewRepository = reviewRepository;
        this.variantRepository = variantRepository;
        this.attributeRepository = attributeRepository;
        this.variantCombinationsRepository = variantCombinationsRepository;
        this.valueRepository = valueRepository;
        this.productValidator = productValidator;
        this.priceValidator = priceValidator;
    }

    public Result createProduct(Product product, ProductPrice price) {

        if (! productValidator.validate(product))
            return Result.failed("Invalid product data.");

        if (! productRepository.isUnique(product))
            return Result.failed("An product with this name already exists.");

        if (!priceValidator.validate(price))
            return Result.failed("Invalid product price data.");

        price.setProductID(product.getID());
        productRepository.add(product);
        priceRepository.add(price);

        return Result.successful("Product and initial price created successfully.");
    }

    public Result deleteProduct(int productID) {

        Product product = productRepository.findByID(productID);
        if (product == null)
            return Result.failed("Product doesn't exist.");


        productRepository.remove(product);
        priceRepository.removeProductID(productID);
        reviewRepository.removeProductID(productID);
        categoryRepository.removeProductID(productID);
        removeVariantCombinations(productID);
        variantRepository.removeProductID(productID);

        return Result.successful("Product deleted successfully.");
    }

    public Result updateProduct(int productID, String field, String value) {

        Product product = productRepository.findByID(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        return switch (field) {

            case "name" -> updateProductName(product, value);
            case "description" -> updateProductDescription(product, value);

            default -> Result.failed("Unknown product field.");
        };
    }

    public Result viewProduct(int productID) {

        Product product = productRepository.findByID(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        ProductPrice price = priceRepository.findCurrentPrice(productID);

        StringBuilder view = new StringBuilder(product.toString());

        view.append(String.format("Current price: %s\n Variants:\n", price.getPrice()));

        appendProductVariants(view, productID);

        return Result.successful("Product details loaded.", view.toString());
    }

    private void removeVariantCombinations(int productID) {

        variantRepository.findVariants(productID)
                            .forEach(variant -> variantCombinationsRepository.removeVariant(variant.getID()));

    }

    private void appendProductVariants(StringBuilder view, int productID) {

        LinkedList<ProductVariant> variants = variantRepository.findVariants(productID);

        if (variants != null)
            for (ProductVariant variant : variants) {

                view.append(String.format("- %s\n", variant));
                appendVariantCombinations(view, variant);
            }
    }

    private void appendVariantCombinations(StringBuilder view, ProductVariant variant) {

        LinkedList<ProductVariantCombination> combinations = variantCombinationsRepository.findVariantCombinations(variant.getID());
        if (combinations == null)
            return;

        for (ProductVariantCombination combination : combinations) {
            
            ProductVariantAttribute attribute = attributeRepository.findByID(combination.getAttributeID());
            ProductVariantValue value = valueRepository.findByID(combination.getValueID());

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
