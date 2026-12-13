package command;

import category.CategoryRepository;
import order.OrderRepository;
import payment.PaymentRepository;
import product.Product;
import product.ProductRepository;
import product.price.ProductPriceRepository;
import product.review.ProductReviewRepository;
import product.variant.ProductVariant;
import product.variant.ProductVariantRepository;
import product.variant.attribute.ProductVariantAttributeRepository;
import product.variant.value.ProductVariantValueRepository;
import role.Role;
import role.RoleRepository;
import user.User;
import user.UserRepository;
import util.entity.BaseEntity;
import util.list.ErrorMessageList;
import util.repository.BaseRepository;
import util.status.LogicException;


public class StoreService {

    private static StoreService instance;

    private final UserRepository userRepository = new UserRepository();
    private final RoleRepository roleRepository = new RoleRepository();
    private final ProductRepository productRepository = new ProductRepository();
    private final ProductPriceRepository priceRepository = new ProductPriceRepository();
    private final ProductReviewRepository reviewRepository = new ProductReviewRepository();
    private final CategoryRepository categoryRepository = new CategoryRepository();
    private final ProductVariantRepository variantRepository = new ProductVariantRepository();
    private final ProductVariantAttributeRepository attributeRepository = new ProductVariantAttributeRepository();
    private final ProductVariantValueRepository valueRepository = new ProductVariantValueRepository();
    private final OrderRepository orderRepository = new OrderRepository();
    private final PaymentRepository paymentRepository = new PaymentRepository();

    private StoreService() {}

    public static StoreService getInstance() {

        if(instance == null)
            return instance = new StoreService();

        return instance;
    }

    /* Create workflow: Get Instance -> Check Unique fields -> Execute create */

    /* Create workflow: Get Instance -> Check Unique fields -> Execute create */
    /* Delete workflow: Get Instance -> Execute delete -> Delete/Update any instance references */
    /* Update workflow: Get Instance -> Select field needed for update -> Check Unique fields -> Execute update */
    /* View workflow: Get Instance -> Execute toString() -> return String */

    /* Error handling workflow: Controller wants to execute a command -> The state handler executes the command -> Controller check State */

    public Void registerAccount(User user) {

        if(userRepository.findByEmail(user.getEmail()) != null)
            throw new LogicException(ErrorMessageList.fieldNotUnique("User", "email", user.getEmail()));

        userRepository.add(user);

        return null;
    }

    public Void deleteAccount(User user) {

        userRepository.remove(user);

        orderRepository.removeUserId(user.getId());
        reviewRepository.removeUserId(user.getId());

        return null;
    }

    public Void updateAccountInfo(User user, String field, String value) {

        switch (field) {

            case "first name" -> user.setFirstName(value);
            case "last name" -> user.setLastName(value);
            case "address" -> user.setAddress(value);
            case "email" -> userRepository.changeUserEmail(user, value);
            case "password" -> user.setPassword(value);

            default -> throw new LogicException(ErrorMessageList.fieldNotFound("User", field));
        }

        return null;
    }

    public String viewAccountInfo(User user) {

        String userInfo = user.toString();
        String roleInfo = roleRepository.getRolesToString(user.getRoleIDs());

        return String.format("%s Roles: \n %s \n", userInfo, roleInfo);
    }

    public String viewAllAccountsInfo() {

        StringBuilder info = new StringBuilder();

        for(User user : userRepository.getRepository())
            info.append(viewAccountInfo(user));

        return info.toString();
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

        if(roleRepository.findByName(role.getName()) != null)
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

        if(productRepository.findByName(product.getName()) != null)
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

        if(! variantRepository.checkUnique(variant))
            throw new LogicException(ErrorMessageList.productVariantNotUnique(variant.getProductId()));

        variantRepository.add(variant);
        return null;
    }

    public Void deleteProductVariant(ProductVariant variant) {

        if(! variantRepository.checkUnique(variant))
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

    public  <T extends BaseEntity> T findInstance(BaseRepository<T> repository, int instanceID) {

        return repository.findById(instanceID);
    }


    public UserRepository getUserRepository() {
        return userRepository;
    }

    public RoleRepository getRoleRepository() {
        return roleRepository;
    }

    public ProductRepository getProductRepository() {
        return productRepository;
    }

    public ProductPriceRepository getPriceRepository() {
        return priceRepository;
    }

    public ProductReviewRepository getReviewRepository() {
        return reviewRepository;
    }

    public CategoryRepository getCategoryRepository() {
        return categoryRepository;
    }

    public ProductVariantRepository getVariantRepository() {
        return variantRepository;
    }

    public ProductVariantAttributeRepository getAttributeRepository() {
        return attributeRepository;
    }

    public ProductVariantValueRepository getValueRepository() {
        return valueRepository;
    }

    public OrderRepository getOrderRepository() {
        return orderRepository;
    }

    public PaymentRepository getPaymentRepository() {
        return paymentRepository;
    }
}
