package category;

import util.repository.NamedRepository;

import java.util.LinkedList;
import java.util.Set;
import java.util.stream.Collectors;

public class CategoryRepository extends NamedRepository<Category> {

    public Set<Integer> findInnerCategories(int categoryID) {

        return this.getStream()
                    .filter(category -> category.getID() == categoryID)
                    .map(Category::getInnerCategoryIDs)
                    .findFirst()
                    .orElse(null);
    }

    public LinkedList<Category> findProductCategories(int productID) {

        LinkedList<Category> categories = this.getStream()
                                                .filter(category -> category.haveProduct(productID))
                                                .collect(Collectors.toCollection(LinkedList::new));

        return categories.isEmpty() ? null : categories;
    }


    public void removeProductID(int productID) {

        this.findProductCategories(productID)
                .forEach(category -> category.removeProduct(productID));
    }

    public void removeInnerCategoryID(int categoryID) {

        this.getRepository()
                .forEach(category -> category.removeInnerCategory(categoryID));
    }

    @Override
    public boolean isUnique(Category category) {
        return findByName(category.getName()) == null;
    }
}
