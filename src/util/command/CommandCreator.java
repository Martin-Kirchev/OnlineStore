package util.command;

import util.command.list.*;
import user.User;
import role.Role;
import category.Category;
import product.price.ProductPrice;
import product.review.ProductReview;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.combination.ProductVariantCombination;
import product.variant.value.ProductVariantValue;
import util.component.ServiceCreator;
import util.input.create.CreateOrderData;
import util.input.create.CreateProductData;
import util.input.create.CreateProductVariantData;
import util.input.CommandInput;
import util.input.IdPair;
import util.input.update.UpdateFieldData;

public class CommandCreator {

    public Command create(ServiceCreator serviceCreator, CommandInput<?> input) {

        return switch (input.getCommandName()) {

            case "create user" -> new CreateUserCommand(serviceCreator.getUserService(), (User) input.getParameter());

            case "create role" -> new CreateRoleCommand(serviceCreator.getRoleService(), (Role) input.getParameter());

            case "create category" -> new CreateCategoryCommand(serviceCreator.getCategoryService(), (Category) input.getParameter());

            case "create product" -> new CreateProductCommand(serviceCreator.getProductService(), (CreateProductData) input.getParameter());

            case "create product price" -> new CreateProductPriceCommand(serviceCreator.getProductPriceService(), (ProductPrice) input.getParameter());

            case "create product variant" -> new CreateProductVariantCommand(serviceCreator.getProductVariantService(), (CreateProductVariantData) input.getParameter());

            case "create product variant attribute" -> new CreateProductVariantAttributeCommand(serviceCreator.getProductVariantAttributeService(), (ProductVariantAttribute) input.getParameter());

            case "create product variant value" -> new CreateProductVariantValueCommand(serviceCreator.getProductVariantValueService(), (ProductVariantValue) input.getParameter());

            case "create product review" -> new CreateProductReviewCommand(serviceCreator.getProductReviewService(), (ProductReview) input.getParameter());

            case "create order" -> new CreateOrderCommand(serviceCreator.getOrderService(), (CreateOrderData) input.getParameter());

            case "delete user" -> new DeleteUserCommand(serviceCreator.getUserService(), (Integer) input.getParameter());

            case "delete role" -> new DeleteRoleCommand(serviceCreator.getRoleService(), (Integer) input.getParameter());

            case "delete category" -> new DeleteCategoryCommand(serviceCreator.getCategoryService(), (Integer) input.getParameter());

            case "delete product" -> new DeleteProductCommand(serviceCreator.getProductService(), (Integer) input.getParameter());

            case "delete product price" -> new DeleteProductPriceCommand(serviceCreator.getProductPriceService(), (Integer) input.getParameter());

            case "delete product variant" -> new DeleteProductVariantCommand(serviceCreator.getProductVariantService(), (Integer) input.getParameter());

            case "delete product variant attribute" -> new DeleteProductVariantAttributeCommand(serviceCreator.getProductVariantAttributeService(), (Integer) input.getParameter());

            case "delete product variant value" -> new DeleteProductVariantValueCommand(serviceCreator.getProductVariantValueService(), (Integer) input.getParameter());

            case "delete product review" -> new DeleteProductReviewCommand(serviceCreator.getProductReviewService(), (Integer) input.getParameter());

            case "view user" -> new ViewUserCommand(serviceCreator.getUserService(), (Integer) input.getParameter());

            case "view role" -> new ViewRoleCommand(serviceCreator.getRoleService(), (Integer) input.getParameter());

            case "view category" -> new ViewCategoryCommand(serviceCreator.getCategoryService(), (Integer) input.getParameter());

            case "view inner categories" -> new ViewInnerCategoriesCommand(serviceCreator.getCategoryService(), (Integer) input.getParameter());

            case "view category products" -> new ViewCategoryProductsCommand(serviceCreator.getCategoryService(), (Integer) input.getParameter());

            case "view product" -> new ViewProductCommand(serviceCreator.getProductService(), (Integer) input.getParameter());

            case "view product prices" -> new ViewProductPricesCommand(serviceCreator.getProductPriceService(), (Integer) input.getParameter());

            case "view product reviews" -> new ViewProductReviewsCommand(serviceCreator.getProductReviewService(), (Integer) input.getParameter());

            case "view product variant attribute" -> new ViewProductVariantAttributeCommand(serviceCreator.getProductVariantAttributeService(), (Integer) input.getParameter());

            case "view product variant value" -> new ViewProductVariantValueCommand(serviceCreator.getProductVariantValueService(), (Integer) input.getParameter());

            case "view order" -> new ViewOrderCommand(serviceCreator.getOrderService(), (Integer) input.getParameter());

            case "update user" -> new UpdateUserCommand(serviceCreator.getUserService(), updateInput(input));

            case "update role" -> new UpdateRoleCommand(serviceCreator.getRoleService(), updateInput(input));

            case "update category" -> new UpdateCategoryCommand(serviceCreator.getCategoryService(), updateInput(input));

            case "update product" -> new UpdateProductCommand(serviceCreator.getProductService(), updateInput(input));

            case "update product price" -> new UpdateProductPriceCommand(serviceCreator.getProductPriceService(), updateInput(input));

            case "update product variant" -> new UpdateProductVariantCommand(serviceCreator.getProductVariantService(), updateInput(input));

            case "update product variant attribute" -> new UpdateProductVariantAttributeCommand(serviceCreator.getProductVariantAttributeService(), updateInput(input));

            case "update product variant value" -> new UpdateProductVariantValueCommand(serviceCreator.getProductVariantValueService(), updateInput(input));

            case "update product review" -> new UpdateProductReviewCommand(serviceCreator.getProductReviewService(), updateInput(input));

            case "update order" -> new UpdateOrderCommand(serviceCreator.getOrderService(), updateInput(input));

            case "give user role" -> {
                IdPair ids = (IdPair) input.getParameter();
                new GiveUserRoleCommand(serviceCreator.getUserService(), ids.getFirstID(), ids.getSecondID());
            }

            case "remove user role" -> {
                IdPair ids = (IdPair) input.getParameter();
                new RemoveUserRoleCommand(serviceCreator.getUserService(), ids.getFirstID(), ids.getSecondID());
            }

            case "add product to category" -> {
                IdPair ids = (IdPair) input.getParameter();
                new AddProductToCategoryCommand(serviceCreator.getCategoryService(), ids.getFirstID(), ids.getSecondID());
            }

            case "remove product from category" -> {
                IdPair ids = (IdPair) input.getParameter();
                new RemoveProductFromCategoryCommand(serviceCreator.getCategoryService(), ids.getFirstID(), ids.getSecondID());
            }

            case "add product variant combination" -> new AddProductVariantCombinationCommand(serviceCreator.getProductVariantCombinationService(), (ProductVariantCombination) input.getParameter());

            case "remove product variant combination" -> new RemoveProductVariantCombinationCommand(serviceCreator.getProductVariantCombinationService(), (ProductVariantCombination) input.getParameter());

            default -> null;
        };
    }

    private UpdateFieldData updateInput(CommandInput<?> input) {
        return (UpdateFieldData) input.getParameter();
    }

}
