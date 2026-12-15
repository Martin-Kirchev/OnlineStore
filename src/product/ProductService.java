package product;

import category.CategoryRepository;
import product.price.ProductPrice;
import product.price.ProductPriceRepository;
import product.price.ProductPriceValidator;
import product.review.ProductReview;
import product.review.ProductReviewRepository;
import product.review.ProductReviewValidator;
import product.variant.ProductVariant;
import product.variant.ProductVariantRepository;
import product.variant.ProductVariantValidator;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.attribute.ProductVariantAttributeRepository;
import product.variant.attribute.ProductVariantAttributeValidator;
import product.variant.combination.ProductVariantCombination;
import product.variant.combination.ProductVariantCombinationRepository;
import product.variant.value.ProductVariantValueRepository;
import product.variant.value.ProductVariantValueValidator;
import product.variant.value.ProductVariantValue;
import user.User;
import user.UserRepository;
import util.list.RegexList;
import util.result.Result;
import util.result.ResultState;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;


public class ProductService {

    private final UserRepository userRepository;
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
    private final ProductReviewValidator reviewValidator;
    private final ProductVariantValidator variantValidator;
    private final ProductVariantAttributeValidator attributeValidator;
    private final ProductVariantValueValidator valueValidator;

    public ProductService(UserRepository userRepository, CategoryRepository categoryRepository, ProductRepository productRepository, ProductPriceRepository priceRepository, ProductReviewRepository reviewRepository, ProductVariantRepository variantRepository, ProductVariantAttributeRepository attributeRepository, ProductVariantCombinationRepository variantCombinationsRepository, ProductVariantValueRepository valueRepository, ProductValidator productValidator, ProductPriceValidator priceValidator, ProductReviewValidator reviewValidator, ProductVariantValidator variantValidator, ProductVariantAttributeValidator attributeValidator, ProductVariantValueValidator valueValidator) {

        this.userRepository = userRepository;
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
        this.reviewValidator = reviewValidator;
        this.variantValidator = variantValidator;
        this.attributeValidator = attributeValidator;
        this.valueValidator = valueValidator;
    }

    /* Product */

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

    /* Product price */

    public Result createProductPrice(ProductPrice price) {

        if (! priceValidator.validate(price))
            return Result.failed("Invalid product price data.");

        if (productRepository.findByID(price.getProductID()) == null)
            return Result.failed("Product was not found.");

        priceRepository.add(price);
        return Result.successful("Product price created successfully.");
    }

    public Result deleteProductPrice(int priceID) {

        ProductPrice price = priceRepository.findByID(priceID);
        if (price == null)
            return Result.failed("Product price doesn't exist.");

        if (!priceRepository.hasOtherPrice(price.getProductID(), priceID))
            return Result.failed("Cannot delete the product's only price.");

        priceRepository.remove(price);
        return Result.successful("Product price deleted successfully.");
    }

    public Result updateProductPrice(int priceID, String field, String value) {

        ProductPrice price = priceRepository.findByID(priceID);
        if (price == null)
            return Result.failed("Product price was not found.");

        return switch (field) {

            case "price" -> updateProductPriceAmount(price, value);

            default -> Result.failed("Unknown product price field.");
        };
    }

    public Result viewProductPrices(int productID) {

        Product product = productRepository.findByID(productID);

        if (product == null)
            return Result.failed("Product was not found.");

        LinkedList<ProductPrice> prices = priceRepository.findProductPrices(productID);
        if (prices == null)
            return Result.successful("No product prices found.", "No price history for this product.");

        return Result.successful("Product price history loaded.", formatProductPrices(prices));
    }

    /* Product review */

    public Result createProductReview(ProductReview review) {

        if (! reviewValidator.validate(review))
            return Result.failed("Invalid product review data.");

        if (! reviewRepository.isUnique(review))
            return Result.failed("This user has already reviewed this product.");

        if (userRepository.findByID(review.getUserID()) == null)
            return Result.failed("Review user was not found.");

        if (productRepository.findByID(review.getProductID()) == null)
            return Result.failed("Review product was not found.");

        reviewRepository.add(review);
        return Result.successful("Product review created successfully.");
    }

    public Result deleteProductReview(int reviewID) {

        ProductReview review = reviewRepository.findByID(reviewID);
        if (review == null)
            return Result.failed("Product review doesn't exist.");

        reviewRepository.remove(review);
        return Result.successful("Product review deleted successfully.");
    }

    public Result updateProductReview(int reviewID, String field, String value) {

        ProductReview review = reviewRepository.findByID(reviewID);
        if (review == null)
            return Result.failed("Product review was not found.");

        return switch (field) {

            case "rating" -> updateReviewRating(review, value);
            case "description" -> updateReviewDescription(review, value);

            default -> Result.failed("Unknown product review field.");
        };
    }

    public Result viewProductReviews(int productID) {

        Product product = productRepository.findByID(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        LinkedList<ProductReview> reviews = reviewRepository.findProductReviews(productID);
        if (reviews == null)
            return Result.successful("No product reviews found.", "No reviews for this product.");

        return Result.successful("Product reviews loaded.", formatProductReviews(reviews));
    }


    /* Product variant */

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


    /* Product variant attribute */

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


    /* Product variant value */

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



    private String formatProductPrices(LinkedList<ProductPrice> prices) {

        StringBuilder view = new StringBuilder();

        for (ProductPrice price : prices)
            view.append(String.format("%s\n", price));

        return view.toString();
    }

    private String formatProductReviews(LinkedList<ProductReview> reviews) {

        StringBuilder view = new StringBuilder();

        for (ProductReview review : reviews) {

            User reviewer = userRepository.findByID(review.getUserID());

            String reviewerDetails = reviewer == null ? "Unknown user" : reviewer.toString();

            view.append(String.format("Review #%d by %s\n Rating: %d\n Date: %s\n%s\n",
                    review.getID(), reviewerDetails, review.getRating(),
                    review.getTimestamp(), review.getDescription()));
        }

        return view.toString();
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

    private Result updateProductPriceAmount(ProductPrice price, String value) {

        if (! priceValidator.validateDouble(value))
            return Result.failed("Invalid price.");

        double amount = Double.parseDouble(value);
        if (! priceValidator.validateField(amount))
            return Result.failed("Invalid price.");

        price.setPrice(amount);
        return Result.successful("Price updated successfully.");
    }

    private Result updateReviewRating(ProductReview review, String value) {

        if (! reviewValidator.validateInteger(value))
            return Result.failed("Invalid rating.");

        int rating = Integer.parseInt(value);
        if (! reviewValidator.validateField(rating))
            return Result.failed("Invalid rating.");

        review.setRating(rating);
        return Result.successful("Rating updated successfully.");
    }

    private Result updateReviewDescription(ProductReview review, String value) {

        if (! reviewValidator.validateField(value, RegexList.reviewDescription))
            return Result.failed("Invalid description.");

        review.setDescription(value);
        return Result.successful("Description updated successfully.");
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

    private Result updateAttributedName(ProductVariantAttribute attribute, String value) {

        if (! attributeValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        ProductVariantAttribute attributeWithName = attributeRepository.findByName(value);
        if (attributeWithName != null && attributeWithName != attribute)
            return Result.failed("Name is not unique");

        attribute.setName(value);
        return Result.successful("Name updated successfully.");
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
