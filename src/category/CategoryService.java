package category;

import product.ProductRepository;
import util.list.RegexList;
import util.result.Result;


public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final CategoryValidator categoryValidator;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository, CategoryValidator categoryValidator) {

        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.categoryValidator = categoryValidator;
    }

    public Result createCategory(Category category) {

        if (! categoryValidator.validate(category))
            return Result.failed("Invalid category data.");

        if (! categoryRepository.isUnique(category))
            return Result.failed("A category with this name already exists.");

        categoryRepository.add(category);
        return Result.successful("Category created successfully.");
    }

    public Result deleteCategory(int categoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category doesn't exist.");

        categoryRepository.removeInnerCategoryID(categoryID);
        categoryRepository.remove(category);

        return Result.successful("Category deleted successfully.");
    }

    public Result viewCategory(int categoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        return Result.successful("Category details loaded.", category.toString());
    }

    public Result updateCategory(int categoryID, String field, String value) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        return switch (field) {

            case "name" -> updateCategoryName(category, value);

            default -> Result.failed("Unknown category field.");
        };
    }

    public Result addInnerCategory(int categoryID, int innerCategoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        Category innerCategory = categoryRepository.findByID(innerCategoryID);
        if (innerCategory == null)
            return Result.failed("Inner category was not found.");

        if (categoryID == innerCategoryID)
            return Result.failed("A category cannot be its own inner category.");

        if (! category.addInnerCategory(innerCategoryID))
            return Result.failed("Category is already linked as an inner category.");

        return Result.successful("Inner category added successfully.");
    }

    public Result removeInnerCategory(int categoryID, int innerCategoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        if (!category.removeInnerCategory(innerCategoryID))
            return Result.failed("Inner category link was not found.");

        return Result.successful("Inner category removed successfully.");
    }

    public Result viewInnerCategories(int categoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        StringBuilder view = new StringBuilder();

        for (int innerCategoryID : category.getInnerCategoryIDs())
            view.append(String.format("%s\n", categoryRepository.findByID(innerCategoryID)));

        return Result.successful("Inner categories loaded.", view.toString());
    }

    public Result addProduct(int categoryID, int productID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        if (productRepository.findByID(productID) == null)
            return Result.failed("Product was not found.");

        if (!category.addProduct(productID))
            return Result.failed("Product is already linked to this category.");

        return Result.successful("Product added to category successfully.");
    }

    public Result removeProduct(int categoryID, int productID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        if (!category.removeProduct(productID))
            return Result.failed("Product is not linked to this category.");

        return Result.successful("Product removed from category successfully.");
    }

    public Result viewProducts(int categoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        StringBuilder view = new StringBuilder();
        for (int productID : category.getProductIDs())
            view.append(String.format("%s\n", productRepository.findByID(productID)));

        return Result.successful("Category products loaded.", view.toString());
    }


    private Result updateCategoryName(Category category, String value) {

        if (! categoryValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        Category categoryWithName = categoryRepository.findByName(value);
        if (categoryWithName != null && categoryWithName != category)
            return Result.failed("Name is not unique.");

        category.setName(value);
        return Result.successful("Name updated successfully.");
    }

}


