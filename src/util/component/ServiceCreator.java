package util.component;

import category.*;
import order.*;
import order.item.*;
import payment.*;
import product.*;
import product.price.*;
import product.review.*;
import product.variant.*;
import product.variant.attribute.*;
import product.variant.combination.*;
import product.variant.value.*;
import role.*;
import user.*;

public class ServiceCreator {

    private UserService userService;
    private RoleService roleService;
    private CategoryService categoryService;
    private ProductService productService;
    private ProductPriceService productPriceService;
    private ProductReviewService productReviewService;
    private ProductVariantService productVariantService;
    private ProductVariantAttributeService productVariantAttributeService;
    private ProductVariantValueService productVariantValueService;
    private ProductVariantCombinationService productVariantCombinationService;
    private OrderService orderService;
    private OrderItemService orderItemService;
    private PaymentService paymentService;

    public ServiceCreator() {

        createServices();
    }

    private void createServices() {

        orderItemService = new OrderItemService(new OrderItemRepository(), new OrderItemValidator());

        productVariantCombinationService = new ProductVariantCombinationService(new ProductVariantCombinationRepository(), new ProductVariantCombinationValidator());

        paymentService = new PaymentService(new PaymentRepository(), new PaymentValidator());

        productService = new ProductService(new ProductRepository(), new ProductValidator(), new ProductPriceValidator());

        productVariantService = new ProductVariantService(new ProductVariantRepository(), new ProductVariantValidator());

        productPriceService = new ProductPriceService(new ProductPriceRepository(), new ProductPriceValidator());

        productReviewService = new ProductReviewService(new ProductReviewRepository(), new ProductReviewValidator());

        categoryService = new CategoryService(new CategoryRepository(), new CategoryValidator());

        productVariantAttributeService = new ProductVariantAttributeService(new ProductVariantAttributeRepository(), new ProductVariantAttributeValidator());

        productVariantValueService = new ProductVariantValueService(new ProductVariantValueRepository(), new ProductVariantValueValidator());

        orderService = new OrderService(new OrderRepository(), new OrderValidator());

        roleService = new RoleService(new RoleRepository(), new RoleValidator());

        userService = new UserService(new UserRepository(), new UserValidator());

        productVariantAttributeService.connect(productVariantCombinationService);

        productVariantValueService.connect(productVariantCombinationService);

        productVariantService.connect(productVariantCombinationService, productVariantAttributeService, productVariantValueService, productService, orderItemService);

        productPriceService.connect(productService);

        categoryService.connect(productService);

        productReviewService.connect(userService, productService);

        productService.connect(productPriceService, productReviewService, productVariantService, categoryService);

        orderService.connect(orderItemService, productVariantService, userService, paymentService);

        roleService.connect(userService);

        userService.connect(roleService, orderService, productReviewService);
    }

    public UserService getUserService() { return userService; }

    public RoleService getRoleService() { return roleService; }

    public CategoryService getCategoryService() { return categoryService; }

    public ProductService getProductService() { return productService; }

    public ProductPriceService getProductPriceService() { return productPriceService; }

    public ProductReviewService getProductReviewService() { return productReviewService; }

    public ProductVariantService getProductVariantService() { return productVariantService; }

    public ProductVariantAttributeService getProductVariantAttributeService() { return productVariantAttributeService; }

    public ProductVariantValueService getProductVariantValueService() { return productVariantValueService; }

    public ProductVariantCombinationService getProductVariantCombinationService() { return productVariantCombinationService; }

    public OrderService getOrderService() { return orderService; }

    public OrderItemService getOrderItemService() { return orderItemService; }

    public PaymentService getPaymentService() { return paymentService; }
}
