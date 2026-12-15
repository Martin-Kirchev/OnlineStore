package product;

import util.repository.NamedRepository;

public class ProductRepository extends NamedRepository<Product> {

    @Override
    public boolean isUnique(Product product) {
        return findByName(product.getName()) == null;
    }

}
