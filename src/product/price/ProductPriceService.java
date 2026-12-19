package product.price;

import product.ProductRepository;

import util.result.Result;
import java.util.LinkedList;

public class ProductPriceService {

    private final ProductRepository productRepository;
    private final ProductPriceRepository priceRepository;
    private final ProductPriceValidator priceValidator;

    public ProductPriceService(ProductRepository productRepository, ProductPriceRepository priceRepository, ProductPriceValidator priceValidator) {
        this.productRepository = productRepository;
        this.priceRepository = priceRepository;
        this.priceValidator = priceValidator;
    }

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

    private String formatProductPrices(LinkedList<ProductPrice> prices) {

        StringBuilder view = new StringBuilder();

        for (ProductPrice price : prices)
            view.append(String.format("%s\n", price));

        return view.toString();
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
}
