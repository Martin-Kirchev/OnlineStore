package product.price;

import product.ProductService;
import util.input.update.UpdateFieldData;
import util.result.Result;
import util.service.BaseService;
import java.util.LinkedList;

public class ProductPriceService extends BaseService<ProductPrice, ProductPrice, UpdateFieldData> {

    private final ProductPriceRepository priceRepository;
    private final ProductPriceValidator priceValidator;
    private final ProductService productService;

    public ProductPriceService(ProductPriceRepository priceRepository, ProductPriceValidator priceValidator, ProductService productService) {

        super(priceRepository, priceValidator);

        this.priceRepository = priceRepository;
        this.priceValidator = priceValidator;
        this.productService = productService;
    }

    public Result viewProductPrices(int productID) {

        if (productService.findProductByID(productID) == null)
            return Result.failed("Product was not found.");

        LinkedList<ProductPrice> prices = priceRepository.findProductPrices(productID);
        if (prices == null)
            return Result.successful("No product prices found.", "No price history for this product.");

        return Result.successful("Product price history loaded.", formatProductPrices(prices));
    }

    @Override
    protected ProductPrice createInstance(ProductPrice data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(ProductPrice price, ProductPrice data) {

        if (productService.findProductByID(price.getProductID()) == null)
            return Result.failed("Product was not found.");

        return Result.successful("Product price references are valid.");
    }

    @Override
    protected Result addRelatedInformation(ProductPrice price, ProductPrice data) {
        return Result.successful("Product price created successfully.");
    }

    @Override
    protected Result deleteRelatedInformation(ProductPrice price) {

        if (! priceRepository.hasOtherPrice(price.getProductID(), price.getID()))
            return Result.failed("Cannot delete the product's only price.");

        return Result.successful("Product price can be deleted.");
    }

    @Override
    protected Result updateInstance(ProductPrice price, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "price" -> updateProductPriceAmount(price, changes.getValue());

            default -> Result.failed("Unknown product price field.");
        };
    }

    public void removeProductPrices(int productID) {
        priceRepository.removeProductID(productID);
    }

    public ProductPrice findCurrentPrice(int productID) {
        return priceRepository.findCurrentPrice(productID);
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
