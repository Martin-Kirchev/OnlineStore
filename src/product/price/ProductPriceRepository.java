package product.price;

import util.repository.BaseRepository;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.stream.Collectors;

public class ProductPriceRepository extends BaseRepository<ProductPrice> {

    public ProductPrice findCurrentPrice(int productID) {

        return this.getStream()
                    .filter(productPrice -> productPrice.getProductID() == productID)
                    .max(Comparator.comparing(ProductPrice::getTimestamp))
                    .orElse(null);
    }

    public LinkedList<ProductPrice> findProductPrices(int productID) {

        LinkedList<ProductPrice> prices = this.getStream()
                                                .filter(price -> price.getProductID() == productID)
                                                .sorted(Comparator.comparing(ProductPrice::getTimestamp).reversed())
                                                .collect(Collectors.toCollection(LinkedList::new));

        return prices.isEmpty() ? null : prices;
    }

    public boolean hasOtherPrice(int productID, int priceID) {
        return this.getStream()
                    .anyMatch(price -> price.getProductID() == productID &&
                                                    price.getID() != priceID);
    }

    public void removeProductID(int productID) {

        this.getRepository().removeIf(price -> price.getProductID() == productID);
    }
}
