package user;

import order.OrderService;
import product.review.ProductReviewService;
import role.RoleService;
import util.input.update.UpdateFieldData;
import util.list.RegexList;
import util.result.Result;
import util.service.BaseService;


public class UserService extends BaseService<User, User, UpdateFieldData> {

    private final UserRepository userRepository;
    private final UserValidator userValidator;
    private final RoleService roleService;
    private final OrderService orderService;
    private final ProductReviewService reviewService;

    public UserService(UserRepository userRepository, UserValidator userValidator, RoleService roleService, OrderService orderService, ProductReviewService reviewService) {

        super(userRepository, userValidator);

        this.userRepository = userRepository;
        this.userValidator = userValidator;
        this.roleService = roleService;
        this.orderService = orderService;
        this.reviewService = reviewService;
    }

    public Result giveUserRole(int userID, int roleID) {

        User user = userRepository.findByID(userID);
        if (user == null)
            return Result.failed("User was not found.");

        if (roleService.findRoleByID(roleID) == null)
            return Result.failed("Role was not found.");

        if (! user.addRole(roleID))
            return Result.failed("Could not add role to user.");

        return Result.successful("Role added successfully.");
    }

    public Result removeUserRole(int userID, int roleID) {

        User user = userRepository.findByID(userID);
        if (user == null)
            return Result.failed("User was not found.");

        if (! user.removeRole(roleID))
            return Result.failed("Could not remove role from user.");

        return Result.successful("Role removed successfully.");
    }

    public Result viewUser(int userID) {

        User user = userRepository.findByID(userID);
        if (user == null)
            return Result.failed("User was not found.");

        String roleNames = getRoleNames(user);
        String roles = roleNames.isEmpty() ? "None" : roleNames;

        StringBuilder view = new StringBuilder();

        view.append(user.toString());
        view.append(String.format("\n Roles: %s", roles));

        return Result.successful("User details loaded.", view.toString());
    }

    @Override
    protected User createInstance(User data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(User user, User data) {

        for (int roleID : data.getRoleIDs()) {

            if (roleService.findRoleByID(roleID) == null)
                return Result.failed("User has a invalid role reference.");
        }

        return Result.successful("User role references are valid.");
    }

    @Override
    protected Result addRelatedInformation(User user, User data) {
        return Result.successful("User has no related information to add.");
    }

    @Override
    protected Result deleteRelatedInformation(User user) {

        orderService.removeUserID(user.getID());
        reviewService.removeUserReviews(user.getID());

        return Result.successful("User-related records updated.");
    }

    @Override
    protected Result updateInstance(User user, UpdateFieldData changes) {

        String field = changes.getField();
        String value = changes.getValue();

        return switch (field) {

            case "first name" -> updateUserFirstName(user, value);
            case "last name" -> updateUserLastName(user, value);
            case "address" -> updateUserAddress(user, value);
            case "email" -> updateUserEmail(user, value);
            case "password" -> updateUserPassword(user, value);

            default -> Result.failed("Unknown account field.");
        };
    }

    public User findUserByID(int userID) {
        return userRepository.findByID(userID);
    }

    public void removeRoleFromUsers(int roleID) {
        userRepository.removeRoleID(roleID);
    }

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

        User userWithEmail = userRepository.findByEmail(value);
        if (userWithEmail != null && userWithEmail != user)
            return Result.failed("Email is not unique.");

        user.setEmail(value);
        return Result.successful("Email updated successfully.");
    }

    private Result updateUserPassword(User user, String value) {

        if (! userValidator.validateField(value, RegexList.userPassword))
            return Result.failed("Invalid password.");

        user.setPassword(value);
        return Result.successful("Password updated successfully.");
    }

    private String getRoleNames(User user) {

        StringBuilder roleNames = new StringBuilder();

        for (int roleID : user.getRoleIDs()) {

            String roleName = roleService.findRoleName(roleID);

            roleNames.append(roleName);
            roleNames.append("; ");
        }

        return roleNames.toString();
    }
}


