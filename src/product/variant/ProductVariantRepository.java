package product.variant;

import util.repository.BaseRepository;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class ProductVariantRepository extends BaseRepository<ProductVariant> {

    public ProductVariantRepository() {}

    public LinkedList<ProductVariant> findVariants(int productId) {

        LinkedList<ProductVariant> productVariants = this.getStream()
                                                            .filter(variant -> variant.getProductId() == productId)
                                                            .collect(Collectors.toCollection(LinkedList::new));

        return productVariants.isEmpty() ? null : productVariants;
    }

    public void removeProductID(int productID) {

        this.getStream()
                .filter(variant -> variant.getProductId() == productID)
                .forEach(getRepository()::remove);
    }

    public boolean checkUnique(ProductVariant variant) {

        return this.getStream()
                    .filter(v -> v.getProductId() == variant.getProductId() &&
                            v.getCombinations() == variant.getCombinations())
                    .findAny()
                    .isEmpty();
    }

}
