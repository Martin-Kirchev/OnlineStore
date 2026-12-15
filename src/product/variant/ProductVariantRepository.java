package product.variant;

import util.repository.BaseRepository;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class ProductVariantRepository extends BaseRepository<ProductVariant> {

    public ProductVariantRepository() {}

    public LinkedList<ProductVariant> findVariants(int productID) {

        LinkedList<ProductVariant> productVariants = this.getStream()
                                                            .filter(variant -> variant.getProductID() == productID)
                                                            .collect(Collectors.toCollection(LinkedList::new));

        return productVariants.isEmpty() ? null : productVariants;
    }

    public void removeProductID(int productID) {

        this.getRepository()
                .removeIf(variant -> variant.getProductID() == productID);
    }
}
