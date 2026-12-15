package product.variant.value;

import util.repository.NamedRepository;

public class ProductVariantValueRepository extends NamedRepository<ProductVariantValue> {

    @Override
    public boolean isUnique(ProductVariantValue value) {
        return findByName(value.getName()) == null;
    }

}
