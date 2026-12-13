package command;

import category.CategoryValidator;
import command.list.CommandList;
import order.OrderValidator;
import payment.Payment;
import payment.PaymentValidator;
import product.ProductValidator;
import product.price.ProductPriceValidator;
import product.review.ProductReview;
import product.review.ProductReviewValidator;
import product.variant.ProductVariantValidator;
import product.variant.attribute.ProductVariantAttributeValidator;
import product.variant.value.ProductVariantValueValidator;
import role.Role;
import role.RoleValidator;
import user.User;
import user.UserValidator;
import util.entity.BaseEntity;
import util.validator.BaseValidator;

import java.util.LinkedList;
import java.util.Scanner;

public class UserInterface {

    private static UserInterface instance;
    private final static Scanner sc = new Scanner(System.in);

    private final UserValidator userValidator = new UserValidator();
    private final RoleValidator roleValidator = new RoleValidator();
    private final ProductValidator productValidator = new ProductValidator();
    private final ProductPriceValidator priceValidator = new ProductPriceValidator();
    private final ProductReviewValidator reviewValidator = new ProductReviewValidator();
    private final CategoryValidator categoryValidator = new CategoryValidator();
    private final ProductVariantValidator variantValidator = new ProductVariantValidator();
    private final ProductVariantAttributeValidator attributeValidator = new ProductVariantAttributeValidator();
    private final ProductVariantValueValidator valueValidator = new ProductVariantValueValidator();
    private final OrderValidator orderValidator = new OrderValidator();
    private final PaymentValidator paymentValidator = new PaymentValidator();

    /* create -> validate -> add */
    /* return: LIST_WITH_PARAMETHERSD -> (SHOULD_RETURN|COMMAND|PARAMETER1|PARAMETER2) */

    private UserInterface() {}

    public static UserInterface getInstance() {

        if(instance == null)
            return instance = new UserInterface();

        return instance;
    }



    public static LinkedList<Object> getInput() {

        LinkedList<Object> list = new LinkedList<>();

        System.out.print("What command do you want to do: ");
        CommandList commandName = CommandList.valueOf(sc.nextLine());

        list.add(command);

        switch (command){

            case REGISTER_USER -> getUser(list);
            case ADD_USER_ROLE -> getRole(list);


        }


        return list;
    }


    private <T extends BaseEntity> void getUser(LinkedList<Object> list) {

        User user = new User(inputString("first name"), inputString("last name"), inputString("address"), inputString("email"), inputString("password"));

       validateAndAdd(list, user, userValidator);
    }

    private <T extends BaseEntity> void getRole(LinkedList<Object> list) {

        Role role = new Role(inputString("name"));

        validateAndAdd(list, role, roleValidator);
    }

    private <T extends BaseEntity> void getPayment(LinkedList<Object> list) {

        Payment payment = new Payment(inputString("type"), inputString("status"), inputDouble("price"));

        validateAndAdd(list, payment, paymentValidator);
    }

    private <T extends BaseEntity> void getReview(LinkedList<Object> list) {

        ProductReview review = new ProductReview(inputInt("userId"),inputInt("productId"),inputInt("rating"), inputString("description"), inputString("timestamp"));

        validateAndAdd(list, review, reviewValidator);
    }

    private <T extends BaseEntity> void validateAndAdd(LinkedList<Object> list, T object, BaseValidator<T> validator) {

        validator.validate(object);
        list.add(object);
    }

    private String inputString(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextLine();
    }

    private int inputInt(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextInt();
    }

    private double inputDouble(String field) {

        System.out.printf("Type %s: ", field);
        return sc.nextDouble();
    }

}
