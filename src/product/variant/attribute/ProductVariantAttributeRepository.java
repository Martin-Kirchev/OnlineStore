package product.variant.attribute;

import util.repository.NamedRepository;

public class ProductVariantAttributeRepository extends NamedRepository<ProductVariantAttribute> {

    @Override
    public boolean isUnique(ProductVariantAttribute attribute) {
        return findByName(attribute.getName()) == null;
    }

}
