package command;

import category.CategoryRepository;
import category.CategoryValidator;
import order.OrderRepository;
import order.OrderValidator;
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
import product.variant.attribute.ProductVariantAttributeRepository;
import product.variant.attribute.ProductVariantAttributeValidator;
import product.variant.value.ProductVariantValueRepository;
import product.variant.value.ProductVariantValueValidator;
import role.Role;
import role.RoleRepository;
import role.RoleValidator;
import user.User;
import user.UserRepository;
import user.UserValidator;
import util.entity.BaseEntity;
import util.list.ErrorMessageList;
import util.list.RegexList;
import util.repository.BaseRepository;
import util.result.Result;


public class StoreService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ProductRepository productRepository;
    private final ProductPriceRepository priceRepository;
    private final ProductReviewRepository reviewRepository;
    private final CategoryRepository categoryRepository;
    private final ProductVariantRepository variantRepository;
    private final ProductVariantAttributeRepository attributeRepository;
    private final ProductVariantValueRepository valueRepository;
    private final OrderRepository orderRepository;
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


    /* Create workflow: Get Instance -> Check Unique fields -> Execute create */

    /* Create workflow: Get Instance -> Check Unique fields -> Execute create */
    /* Delete workflow: Get Instance -> Execute delete -> Delete/Update any instance references */
    /* Update workflow: Get Instance -> Select field needed for update -> Check Unique fields -> Execute update */
    /* View workflow: Get Instance -> Execute toString() -> return String */

    /* Error handling workflow: Controller wants to execute a command -> The state handler executes the command -> Controller check State */

    public Result registerAccount(User user) {

        if (userValidator.validate(user))
            return Result.failed("Invalid user data.");

        if (userRepository.findByEmail(user.getEmail()) != null)
            return Result.failed("An account with this email already exists.");

        if (userRepository.add(user))
            return Result.failed("Could not register the account.");

        return Result.successful("Account registered successfully.");
    }

    public Result deleteAccount(int userID) {

        if (userRepository.remove(userID))
            return Result.failed("Could not delete the account.");

        orderRepository.removeUserId(userID);
        reviewRepository.removeUserId(userID);

        return Result.successful("Account deleted successfully.");
    }

    public Result updateAccountInfo(int userID, String field, String value) {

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

    public Result viewAccountInfo(int userID) {

        User user = userRepository.findById(userID);
        if (user == null)
            return Result.failed("User was not found.");

        String userInfo = user.toString();
        String roleInfo = roleRepository.getRolesToString(user.getRoleIDs());

        return Result.successful("User information was found.", String.format("%s Roles: \n %s \n", userInfo, roleInfo));
    }

    public Result viewAllAccountsInfo() {

        StringBuilder info = new StringBuilder();

        for(User user : userRepository.getRepository())
            info.append(viewAccountInfo(user.getId()).getData().toString());

        return Result.successful("Users information was found.", info.toString());
    }

    public Void createAccountRole(User user, Role role) {

        user.addRole(role.getId());
        return null;
   }

    public Void removeAccountRole(User user, Role role) {

        user.removeRole(role.getId());
        return null;
    }

    public Void createRole(Role role) {

        if (roleRepository.findByName(role.getName()) != null)
            throw new LogicException(ErrorMessageList.fieldNotUnique("Role", "name", role.getName()));

        roleRepository.add(role);

        return null;
    }

    public Void deleteRole(Role role) {

        roleRepository.remove(role);

        userRepository.removeRoleID(role.getId());

        return null;
    }

    public Void updateRoleInfo(Role role, RoleField field, String value) {

        switch (field) {

            case NAME -> roleRepository.changeInstanceName(role, value);

            default -> throw new LogicException(ErrorMessageList.fieldNotFound("Role", field.toString()));
        }

        return null;
    }

    public String viewRoleInfo(Role role) {

        return role.toString();
    }

    public String viewALLRolesInfo() {

        StringBuilder info = new StringBuilder();

        for(Role role : roleRepository.getRepository())
            info.append(viewRoleInfo(role));

        return info.toString();
    }

    public Void createProduct(Product product) {

        if (productRepository.findByName(product.getName()) != null)
            throw new LogicException(ErrorMessageList.fieldNotUnique("Product", "name", product.getName()));

        productRepository.add(product);
        return null;
    }

    public Void deleteProduct(Product product) {

        productRepository.remove(product);

        priceRepository.removeProductID(product.getId());
        reviewRepository.removeProductID(product.getId());
        categoryRepository.removeProductID(product.getId());
        variantRepository.removeProductID(product.getId());

        return null;
    }

    public Void updateProductInfo(Product product, ProductField field, String value) {

        switch (field) {

            case NAME -> productRepository.changeInstanceName(product, value);
            case DESCRIPTION -> product.setDescription(value);

            default -> throw new LogicException(ErrorMessageList.fieldNotFound("Product", field.toString()));
        }

        return null;
    }

    public Void createProductVariant(ProductVariant variant) {

        if (! variantRepository.checkUnique(variant))
            throw new LogicException(ErrorMessageList.productVariantNotUnique(variant.getProductId()));

        variantRepository.add(variant);
        return null;
    }

    public Void deleteProductVariant(ProductVariant variant) {

        if (! variantRepository.checkUnique(variant))
            throw new LogicException(ErrorMessageList.productVariantNotUnique(variant.getProductId()));

        variantRepository.add(variant);
        return null;
    }

    public Void updateProductVariantInfo(Role role, RoleField field, String value) {

        switch (field) {

            case NAME -> roleRepository.changeInstanceName(role, value);

            default -> throw new LogicException(ErrorMessageList.fieldNotFound("Role", field.toString()));
        }

        return null;
    }



    /* Helper Functions */

    private Result updateUserFirstName(User user, String value) {

        if (userValidator.validateField(value, RegexList.userName))
            return Result.failed("Invalid first name.");

        user.setFirstName(value);
        return Result.successful("First name updated successfully.");
    }

    private Result updateUserLastName(User user, String value) {

        if (userValidator.validateField(value, RegexList.userName))
            return Result.failed("Invalid last name.");

        user.setLastName(value);
        return Result.successful("Last name updated successfully.");
    }

    private Result updateUserAddress(User user, String value) {

        if (userValidator.validateField(value, RegexList.userAddress))
            return Result.failed("Invalid address.");

        user.setAddress(value);
        return Result.successful("Address updated successfully.");
    }

    private Result updateUserEmail(User user, String value) {

        if (userValidator.validateField(value, RegexList.userEmail))
            return Result.failed("Invalid email.");

        if (userRepository.isUniqueEmail(value))
            return Result.failed("Could not update email.");

        user.setEmail(value);
        return Result.successful("Email updated successfully.");
    }

    private Result updateUserPassword(User user, String value) {

        if (userValidator.validateField(value, RegexList.userPassword))
            return Result.failed("Invalid password.");

        user.setPassword(value);
        return Result.successful("Password updated successfully.");
    }

}
