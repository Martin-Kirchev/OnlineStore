package category;

import product.ProductService;
import util.input.update.UpdateFieldData;
import util.list.RegexList;
import util.result.Result;
import util.service.BaseService;


public class CategoryService extends BaseService<Category, Category, UpdateFieldData> {

    private final CategoryRepository categoryRepository;
    private final CategoryValidator categoryValidator;
    private final ProductService productService;


    public CategoryService(CategoryRepository categoryRepository, CategoryValidator categoryValidator, ProductService productService) {

        super(categoryRepository, categoryValidator);

        this.categoryRepository = categoryRepository;
        this.categoryValidator = categoryValidator;
        this.productService = productService;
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

        if (! category.removeInnerCategory(innerCategoryID))
            return Result.failed("Inner category link was not found.");

        return Result.successful("Inner category removed successfully.");
    }

    public Result addProduct(int categoryID, int productID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        if (productService.findProductByID(productID) == null)
            return Result.failed("Product was not found.");

        if (! category.addProduct(productID))
            return Result.failed("Product is already linked to this category.");

        return Result.successful("Product added to category successfully.");
    }

    public Result removeProduct(int categoryID, int productID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        if (! category.removeProduct(productID))
            return Result.failed("Product is not linked to this category.");

        return Result.successful("Product removed from category successfully.");
    }

    public Result viewCategory(int categoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        return Result.successful("Category details loaded.", category.toString());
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

    public Result viewProducts(int categoryID) {

        Category category = categoryRepository.findByID(categoryID);
        if (category == null)
            return Result.failed("Category was not found.");

        StringBuilder view = new StringBuilder();
        for (int productID : category.getProductIDs())
            view.append(String.format("%s\n", productService.findProductByID(productID)));

        return Result.successful("Category products loaded.", view.toString());
    }

    @Override
    protected Category createInstance(Category data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(Category category, Category data) {
        return Result.successful("Category references are valid.");
    }

    @Override
    protected Result addRelatedInformation(Category category, Category data) {
        return Result.successful("Category has no related information to add.");
    }

    @Override
    protected Result deleteRelatedInformation(Category category) {

        categoryRepository.removeInnerCategoryID(category.getID());

        return Result.successful("Category links removed.");
    }

    @Override
    protected Result updateInstance(Category category, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "name" -> updateCategoryName(category, changes.getValue());

            default -> Result.failed("Unknown category field.");
        };
    }

    public void removeProductLinks(int productID) {
        categoryRepository.removeProductID(productID);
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


