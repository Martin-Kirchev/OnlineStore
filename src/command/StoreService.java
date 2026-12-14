package command;

import category.CategoryRepository;
import category.CategoryValidator;
import order.OrderRepository;
import order.OrderValidator;
import order.item.OrderItemRepository;
import payment.PaymentRepository;
import payment.PaymentValidator;
import product.Product;
import product.ProductRepository;
import product.ProductValidator;
import product.price.ProductPriceRepository;
import product.price.ProductPriceValidator;
import product.review.ProductReviewRepository;
import product.review.ProductReviewValidator;
import product.variant.ProductVariant;
import product.variant.ProductVariantRepository;
import product.variant.ProductVariantValidator;
import product.variant.attribute.ProductVariantAttribute;
import product.variant.attribute.ProductVariantAttributeRepository;
import product.variant.attribute.ProductVariantAttributeValidator;
import product.variant.combination.ProductVariantCombinationRepository;
import product.variant.value.ProductVariantValueRepository;
import product.variant.value.ProductVariantValueValidator;
import role.Role;
import role.RoleRepository;
import role.RoleValidator;
import user.User;
import user.UserRepository;
import user.UserValidator;
import util.list.RegexList;
import util.result.Result;


public class StoreService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final CategoryRepository categoryRepository;

    private final ProductRepository productRepository;
    private final ProductPriceRepository priceRepository;
    private final ProductReviewRepository reviewRepository;
    private final ProductVariantRepository variantRepository;
    private final ProductVariantAttributeRepository attributeRepository;
    private final ProductVariantCombinationRepository variantCombinationsRepository;
    private final ProductVariantValueRepository valueRepository;

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;

    private final UserValidator userValidator;
    private final RoleValidator roleValidator;
    private final ProductValidator productValidator;
    private final ProductPriceValidator priceValidator;
    private final ProductReviewValidator reviewValidator;
    private final CategoryValidator categoryValidator;
    private final ProductVariantValidator variantValidator;
    private final ProductVariantAttributeValidator attributeValidator;
    private final ProductVariantValueValidator valueValidator;
    private final OrderValidator orderValidator;
    private final PaymentValidator paymentValidator;



    public Result createUser(User user) {

        if (! userValidator.validate(user))
            return Result.failed("Invalid user data.");

        if (! userRepository.isUnique(user))
            return Result.failed("User with this email already exists.");

        userRepository.add(user);

        return Result.successful("User created successfully.");
    }

    public Result deleteUser(int userID) {

        User user = userRepository.findById(userID);
        if (user == null)
            return Result.failed("User doesn't exist.");

        userRepository.remove(user);
        orderRepository.removeUserId(userID);
        reviewRepository.removeUserId(userID);

        return Result.successful("Account deleted successfully.");
    }

    public Result updateAccount(int userID, String field, String value) {

        User user = userRepository.findById(userID);
        if (user == null)
            return Result.failed("User was not found.");

        return switch (field) {

            case "first name" -> updateUserFirstName(user, value);
            case "last name" -> updateUserLastName(user, value);
            case "address" -> updateUserAddress(user, value);
            case "email" -> updateUserEmail(user, value);
            case "password" -> updateUserPassword(user, value);

            default -> Result.failed("Unknown account field.");
        };
    }

    public Result giveUserRole(int userID, int roleID) {

        User user = userRepository.findById(userID);
        if (user == null)
            return Result.failed("User was not found.");

        if (roleRepository.findById(roleID) == null)
            return Result.failed("User was not found.");

        if (! user.addRole(roleID))
            return Result.failed("Could not add role to user.");

        return Result.successful("Role added successfully.");
   }

    public Result removeUserRole(int userID, int roleID) {

        User user = userRepository.findById(userID);
        if (user == null)
            return Result.failed("User was not found.");

        if (! user.removeRole(roleID))
            return Result.failed("Could not remove role from user.");

        return Result.successful("Role added successfully.");
    }

    public Result createRole(Role role) {

        if (! roleValidator.validate(role))
            return Result.failed("Invalid role data.");

        if (roleRepository.isUnique(role))
            return Result.failed("A role with this name already exists.");

        roleRepository.add(role);

        return Result.successful("Role created successfully.");
    }

    public Result deleteRole(int roleID) {

        Role role = roleRepository.findById(roleID);
        if (role == null)
            return Result.failed("Role doesn't exist.");

        roleRepository.remove(role);
        userRepository.removeRoleID(roleID);

        return Result.successful("Role deleted successfully.");
    }

    public Result updateRole(int roleID, String field, String value) {

        Role role = roleRepository.findById(roleID);
        if (role == null)
            return Result.failed("Role was not found.");

        return switch (field) {

            case "name" -> updateRoleName(role, value);

            default -> Result.failed("Unknown role field.");
        };
    }

    public Result createProduct(Product product) {

        if (! productValidator.validate(product))
            return Result.failed("Invalid product data.");

        if (! productRepository.isUnique(product))
            return Result.failed("An product with this name already exists.");

        productRepository.add(product);

        return Result.successful("Product created successfully.");
    }

    public Result deleteProduct(int productID) {

        Product product = productRepository.findById(productID);
        if (product == null)
            return Result.failed("Product doesn't exist.");

        productRepository.remove(product);
        priceRepository.removeProductID(productID);
        reviewRepository.removeProductID(productID);
        categoryRepository.removeProductID(productID);
        variantRepository.removeProductID(productID);

        return Result.successful("Product deleted successfully.");
    }

    public Result updateProduct(int productID, String field, String value) {

        Product product = productRepository.findById(productID);
        if (product == null)
            return Result.failed("Product was not found.");

        return switch (field) {

            case "name" -> updateProductName(product, value);
            case "description" -> updateProductDescription(product, value);

            default -> Result.failed("Unknown product field.");
        };
    }

    public Result createProductVariant(ProductVariant variant) {}

    public Result deleteProductVariant(int variantID) {}

    public Result updateProductVariant(int variantID, String field, String value) {}

    public Result createProductVariantAttribute(ProductVariantAttribute attribute) {

        if (! attributeValidator.validate(attribute))
            return Result.failed("Invalid attribute data.");

        if (! attributeRepository.isUnique(attribute))
            return Result.failed("An attribute with this name already exists.");

        attributeRepository.add(attribute);

        return Result.successful("Attribute created successfully.");
    }

    public Result deleteProductVariantAttribute(int attributeID) {

        ProductVariantAttribute attribute = attributeRepository.findById(attributeID);
        if (attribute == null)
            return Result.failed("Attribute doesn't exist.");

        attributeRepository.remove(attribute);
        variantCombinationsRepository.removeAttribute(attributeID);

        return Result.successful("Account deleted successfully.");
    }

    public Result updateProductVariantAttribute(int attributeID, String field, String value) {

        ProductVariantAttribute attribute = attributeRepository.findById(attributeID);
        if (attribute == null)
            return Result.failed("Attribute was not found.");

        return switch (field) {

            case "name" -> updateAttributedName(attribute, value);

            default -> Result.failed("Unknown attribute field.");
        };
    }


    /* Helper Functions */

    private Result updateUserFirstName(User user, String value) {

        if (! userValidator.validateField(value, RegexList.userName))
            return Result.failed("Invalid first name.");

        user.setFirstName(value);
        return Result.successful("First name updated successfully.");
    }

    private Result updateUserLastName(User user, String value) {

        if (! userValidator.validateField(value, RegexList.userName))
            return Result.failed("Invalid last name.");

        user.setLastName(value);
        return Result.successful("Last name updated successfully.");
    }

    private Result updateUserAddress(User user, String value) {

        if (! userValidator.validateField(value, RegexList.userAddress))
            return Result.failed("Invalid address.");

        user.setAddress(value);
        return Result.successful("Address updated successfully.");
    }

    private Result updateUserEmail(User user, String value) {

        if (! userValidator.validateField(value, RegexList.userEmail))
            return Result.failed("Invalid email.");

        if (userRepository.findByEmail(value) != null)
            return Result.failed("Email is not unique.");

        user.setEmail(value);
        return Result.successful("Email updated successfully.");
    }

    private Result updateUserPassword(User user, String value) {

        if (userValidator.validateField(value, RegexList.userPassword))
            return Result.failed("Invalid password.");

        user.setPassword(value);
        return Result.successful("Password updated successfully.");
    }

    private Result updateRoleName(Role role, String value) {

        if (! roleValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        if (! roleRepository.isNameUnique(value))
            return Result.failed("Name is not unique");

        role.setName(value);
        return Result.successful("Name updated successfully.");
    }

    private Result updateProductName(Product product, String value) {

        if (! productValidator.validateField(value, RegexList.productName))
            return Result.failed("Invalid name.");

        if (! productRepository.isNameUnique(value))
            return Result.failed("Name is not unique");

        product.setName(value);
        return Result.successful("Name updated successfully.");
    }

    private Result updateProductDescription(Product product, String value) {

        if (! productValidator.validateField(value, RegexList.productDescription))
            return Result.failed("Invalid description.");

        product.setDescription(value);
        return Result.successful("Description updated successfully.");
    }

    private Result updateAttributedName(ProductVariantAttribute attribute, String value) {

        if (! attributeValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        if (! attributeRepository.isNameUnique(value))
            return Result.failed("Name is not unique");

        attribute.setName(value);
        return Result.successful("Name updated successfully.");
    }

}
