package util.command;

import category.CategoryService;
import order.OrderService;
import product.ProductService;
import product.price.ProductPriceService;
import product.review.ProductReviewService;
import product.variant.ProductVariantService;
import product.variant.attribute.ProductVariantAttributeService;
import product.variant.combination.ProductVariantCombinationService;
import product.variant.value.ProductVariantValueService;
import role.RoleService;
import util.command.list.*;
import user.UserService;
import user.User;
import role.Role;
import category.Category;
import product.price.ProductPrice;
import product.review.ProductReview;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.combination.ProductVariantCombination;
import product.variant.value.ProductVariantValue;
import util.input.create.CreateOrderData;
import util.input.create.CreateProductData;
import util.input.create.CreateProductVariantData;
import util.input.CommandInput;
import util.input.IdPair;
import util.input.update.UpdateFieldData;
import util.input.update.UpdateInput;

public class CommandCreator {

    private final UserService userService;
    private final RoleService roleService;
    private final CategoryService categoryService;
    private final ProductService productService;
    private final ProductPriceService productPriceService;
    private final ProductReviewService productReviewService;
    private final ProductVariantService productVariantService;
    private final ProductVariantAttributeService productVariantAttributeService;
    private final ProductVariantValueService productVariantValueService;
    private final ProductVariantCombinationService productVariantCombinationService;
    private final OrderService orderService;

    public static Command create(CommandInput<?> input) {

        return switch (input.getCommandName()) {

            case "create user" -> new CreateUserCommand(userService, (User) input.getParameter());

            case "create role" -> new CreateRoleCommand(roleService, (Role) input.getParameter());

            case "create category" -> new CreateCategoryCommand(categoryService, (Category) input.getParameter());

            case "create product" -> new CreateProductCommand(productService, (CreateProductData) input.getParameter());

            case "create product price" -> new CreateProductPriceCommand(productPriceService, (ProductPrice) input.getParameter());

            case "create product variant" -> new CreateProductVariantCommand(productVariantService, (CreateProductVariantData) input.getParameter());

            case "create product variant attribute" -> new CreateProductVariantAttributeCommand(productVariantAttributeService, (ProductVariantAttribute) input.getParameter());

            case "create product variant value" -> new CreateProductVariantValueCommand(productVariantValueService, (ProductVariantValue) input.getParameter());

            case "create product review" -> new CreateProductReviewCommand(productReviewService, (ProductReview) input.getParameter());

            case "create order" -> new CreateOrderCommand(orderService, (CreateOrderData) input.getParameter());

            case "delete user" -> new DeleteUserCommand(userService, (Integer) input.getParameter());

            case "delete role" -> new DeleteRoleCommand(roleService, (Integer) input.getParameter());

            case "delete category" -> new DeleteCategoryCommand(categoryService, (Integer) input.getParameter());

            case "delete product" -> new DeleteProductCommand(productService, (Integer) input.getParameter());

            case "delete product price" -> new DeleteProductPriceCommand(productPriceService, (Integer) input.getParameter());

            case "delete product variant" -> new DeleteProductVariantCommand(productVariantService, (Integer) input.getParameter());

            case "delete product variant attribute" -> new DeleteProductVariantAttributeCommand(productVariantAttributeService, (Integer) input.getParameter());

            case "delete product variant value" -> new DeleteProductVariantValueCommand(productVariantValueService, (Integer) input.getParameter());

            case "delete product review" -> new DeleteProductReviewCommand(productReviewService, (Integer) input.getParameter());

            case "view user" -> new ViewUserCommand(userService, (Integer) input.getParameter());

            case "view role" -> new ViewRoleCommand(roleService, (Integer) input.getParameter());

            case "view category" -> new ViewCategoryCommand(categoryService, (Integer) input.getParameter());

            case "view inner categories" -> new ViewInnerCategoriesCommand(categoryService, (Integer) input.getParameter());

            case "view category products" -> new ViewCategoryProductsCommand(categoryService, (Integer) input.getParameter());

            case "view product" -> new ViewProductCommand(productService, (Integer) input.getParameter());

            case "view product prices" -> new ViewProductPricesCommand(productPriceService, (Integer) input.getParameter());

            case "view product reviews" -> new ViewProductReviewsCommand(productReviewService, (Integer) input.getParameter());

            case "view product variant attribute" -> new ViewProductVariantAttributeCommand(productVariantAttributeService, (Integer) input.getParameter());

            case "view product variant value" -> new ViewProductVariantValueCommand(productVariantValueService, (Integer) input.getParameter());

            case "view order" -> new ViewOrderCommand(orderService, (Integer) input.getParameter());

            case "update user" -> new UpdateUserCommand(userService, updateInput(input));

            case "update role" -> new UpdateRoleCommand(roleService, updateInput(input));

            case "update category" -> new UpdateCategoryCommand(categoryService, updateInput(input));

            case "update product" -> new UpdateProductCommand(productService, updateInput(input));

            case "update product price" -> new UpdateProductPriceCommand(productPriceService, updateInput(input));

            case "update product variant" -> new UpdateProductVariantCommand(productVariantService, updateInput(input));

            case "update product variant attribute" -> new UpdateProductVariantAttributeCommand(productVariantAttributeService, updateInput(input));

            case "update product variant value" -> new UpdateProductVariantValueCommand(productVariantValueService, updateInput(input));

            case "update product review" -> new UpdateProductReviewCommand(productReviewService, updateInput(input));

            case "update order" -> new UpdateOrderCommand(orderService, updateInput(input));

            case "give user role" -> {
                IdPair ids = (IdPair) input.getParameter();
                new GiveUserRoleCommand(userService, ids.getFirstID(), ids.getSecondID());
            }

            case "remove user role" -> {
                IdPair ids = (IdPair) input.getParameter();
                new RemoveUserRoleCommand(userService, ids.getFirstID(), ids.getSecondID());
            }

            case "add product to category" -> {
                IdPair ids = (IdPair) input.getParameter();
                new AddProductToCategoryCommand(categoryService, ids.getFirstID(), ids.getSecondID());
            }

            case "remove product from category" -> {
                IdPair ids = (IdPair) input.getParameter();
                new RemoveProductFromCategoryCommand(categoryService, ids.getFirstID(), ids.getSecondID());
            }

            case "add product variant combination" -> new AddProductVariantCombinationCommand(productVariantCombinationService, (ProductVariantCombination) input.getParameter());

            case "remove product variant combination" -> new RemoveProductVariantCombinationCommand(productVariantCombinationService, (ProductVariantCombination) input.getParameter());

            default -> null;
        };
    }

    private UpdateInput<UpdateFieldData> updateInput(CommandInput<?> input) {
        return (UpdateInput<UpdateFieldData>) input.getParameter();
    }

}
