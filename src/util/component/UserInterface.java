package util.component;

import user.User;
import role.Role;
import category.Category;
import product.Product;
import product.price.ProductPrice;
import product.variant.ProductVariant;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.value.ProductVariantValue;
import product.variant.combination.ProductVariantCombination;
import product.review.ProductReview;
import order.Order;
import order.item.OrderItem;
import payment.Payment;
import util.input.create.CreateProductData;
import util.input.create.CreateProductVariantData;
import util.input.create.CreateOrderData;
import util.input.CommandInput;
import util.input.IdPair;
import util.input.update.UpdateInput;
import util.input.update.UpdateFieldData;
import util.result.Result;

import java.util.LinkedList;
import java.util.Scanner;

public class UserInterface {

    private final Scanner sc = new Scanner(System.in);

    private UserInterface() {}

    public CommandInput<?> getInput() {

        System.out.print("What command do you want to do: ");
        String command = sc.nextLine();

        return switch (command) {

            case "create user" -> new CommandInput<>(command, inputUser());

            case "create role" -> new CommandInput<>(command, inputRole());

            case "create category" -> new CommandInput<>(command, inputCategory());

            case "create product" -> new CommandInput<>(command, inputCreateProductData());

            case "create product price" -> new CommandInput<>(command, inputProductPrice(inputInt("product ID")));

            case "create product variant" -> new CommandInput<>(command, inputCreateProductVariantData());

            case "create product variant attribute" -> new CommandInput<>(command, inputProductVariantAttribute());

            case "create product variant value" -> new CommandInput<>(command, inputProductVariantValue());

            case "create product review" -> new CommandInput<>(command, inputProductReview());

            case "create order" -> new CommandInput<>(command, inputCreateOrderData());

            case "delete user",
                 "view user" -> new CommandInput<>(command, inputInt("user ID"));

            case "delete role",
                 "view role" -> new CommandInput<>(command, inputInt("role ID"));

            case "delete category",
                 "view category",
                 "view inner categories",
                 "view category products" -> new CommandInput<>(command, inputInt("category ID"));

            case "delete product",
                 "view product",
                 "view product prices",
                 "view product reviews" -> new CommandInput<>(command, inputInt("product ID"));

            case "delete product price" -> new CommandInput<>(command, inputInt("price ID"));

            case "delete product variant" -> new CommandInput<>(command, inputInt("variant ID"));

            case "delete product variant attribute",
                 "view product variant attribute" -> new CommandInput<>(command, inputInt("attribute ID"));

            case "delete product variant value",
                 "view product variant value" -> new CommandInput<>(command, inputInt("value ID"));

            case "delete product review" -> new CommandInput<>(command, inputInt("review ID"));

            case "view order" -> new CommandInput<>(command, inputInt("order ID"));

            case "update user",
                 "update role",
                 "update category",
                 "update product",
                 "update product price",
                 "update product variant",
                 "update product variant attribute",
                 "update product variant value",
                 "update product review",
                 "update order" -> new CommandInput<>(command, inputUpdate());

            case "give user role",
                 "remove user role" -> new CommandInput<>(command, inputIDPair("user ID", "role ID"));

            case "add product to category",
                 "remove product from category" -> new CommandInput<>(command, inputIDPair("category ID", "product ID"));

            case "add product variant combination",
                 "remove product variant combination" -> new CommandInput<>(command, inputProductVariantCombination(inputInt("variant ID")));

            default -> new CommandInput<>(command, null);
        };
    }

    public void showResult(Result result) {

        Object data = result.getData();

        if (data != null) {

            System.out.println((String) data);

        } else {
            System.out.println(result.getMessage());
        }
    }

    private User inputUser() {
        return new User(inputInt("ID"), inputString("first name"), inputString("last name"), inputString("address"), inputString("email"), inputString("password"));
    }

    private Role inputRole() {
        return new Role(inputInt("ID"), inputString("name"));
    }

    private Category inputCategory() {
        return new Category(inputInt("ID"), inputString("name"));
    }

    private Product inputProduct(int productID) {
        return new Product(productID, inputString("name"), inputString("description"));
    }

    private ProductPrice inputProductPrice(int productID) {
        return new ProductPrice(inputInt("price ID"), productID, inputString("timestamp"), inputDouble("price"));
    }

    private ProductVariant inputProductVariant() {
        return new ProductVariant(inputInt("ID"), inputInt("product ID"), inputInt("quantity"));
    }

    private ProductVariantAttribute inputProductVariantAttribute() {
        return new ProductVariantAttribute(inputInt("ID"), inputString("name"));
    }

    private ProductVariantValue inputProductVariantValue() {
        return new ProductVariantValue(inputInt("ID"), inputString("name"));
    }

    private ProductVariantCombination inputProductVariantCombination(int variantID) {
        return new ProductVariantCombination(variantID, inputInt("attribute ID"), inputInt("value ID"));
    }

    private ProductReview inputProductReview() {
        return new ProductReview(inputInt("ID"), inputInt("user ID"), inputInt("product ID"), inputInt("rating"), inputString("description"), inputString("timestamp"));
    }

    private Order inputOrder(int orderID, int paymentID) {
        return new Order(orderID, inputInt("user ID"), inputString("timestamp"), paymentID);
    }

    private Payment inputPayment(int paymentID) {
        return new Payment(paymentID, inputString("type"), inputString("status"), inputDouble("price"));
    }

    private OrderItem inputOrderItem(int orderID) {
        return new OrderItem(orderID, inputInt("product variant ID"), inputInt("quantity"));
    }

    private IdPair inputIDPair(String firstField, String secondField) {
        return new IdPair(inputInt(firstField), inputInt(secondField));
    }

    private CreateProductData inputCreateProductData() {
        int productID = inputInt("product ID");
        return new CreateProductData(inputProduct(productID), inputProductPrice(productID));
    }

    private CreateProductVariantData inputCreateProductVariantData() {

        int variantID = inputInt("variant ID");
        ProductVariant variant = new ProductVariant(variantID, inputInt("product ID"), inputInt("quantity"));

        LinkedList<ProductVariantCombination> combinations = new LinkedList<>();

        int count = inputInt("number of combinations");

        for (int i = 0; i < count; i++)
            combinations.add(inputProductVariantCombination(variantID));

        return new CreateProductVariantData(variant, combinations);
    }

    private CreateOrderData inputCreateOrderData() {

        int orderID = inputInt("order ID");
        int paymentID = inputInt("payment ID");

        Order order = inputOrder(orderID, paymentID);
        Payment payment = inputPayment(paymentID);

        LinkedList<OrderItem> items = new LinkedList<>();

        int count = inputInt("number of order items");

        for (int i = 0; i < count; i++)
            items.add(inputOrderItem(orderID));

        return new CreateOrderData(order, payment, items);
    }

    private UpdateInput<UpdateFieldData> inputUpdate() {
        return new UpdateInput<>(inputInt("ID"), new UpdateFieldData(inputString("field"), inputString("value")));
    }

    private String inputString(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextLine();
    }

    private int inputInt(String field) {

        System.out.printf("Type %s: ", field);
        return Integer.parseInt(sc.nextLine());
    }

    private double inputDouble(String field) {

        System.out.printf("Type %s: ", field);
        return Double.parseDouble(sc.nextLine());
    }

}
