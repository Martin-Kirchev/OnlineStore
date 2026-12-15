package user;

import order.OrderRepository;
import product.review.ProductReviewRepository;
import role.RoleRepository;
import util.list.RegexList;
import util.result.Result;


public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final OrderRepository orderRepository;
    private final ProductReviewRepository reviewRepository;
    private final UserValidator userValidator;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, OrderRepository orderRepository, ProductReviewRepository reviewRepository, UserValidator userValidator) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.orderRepository = orderRepository;
        this.reviewRepository = reviewRepository;
        this.userValidator = userValidator;
    }

    public Result createUser(User user) {

        if (! userValidator.validate(user))
            return Result.failed("Invalid user data.");

        if (! userRepository.isUnique(user))
            return Result.failed("User with this email already exists.");

        userRepository.add(user);

        return Result.successful("User created successfully.");
    }

    public Result deleteUser(int userID) {

        User user = userRepository.findByID(userID);
        if (user == null)
            return Result.failed("User doesn't exist.");

        userRepository.remove(user);
        orderRepository.removeUserID(userID);
        reviewRepository.removeUserID(userID);

        return Result.successful("Account deleted successfully.");
    }

    public Result updateAccount(int userID, String field, String value) {

        User user = userRepository.findByID(userID);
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

        User user = userRepository.findByID(userID);
        if (user == null)
            return Result.failed("User was not found.");

        if (roleRepository.findByID(roleID) == null)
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

            String roleName = roleRepository.findByID(roleID).getName();

            roleNames.append(roleName);
            roleNames.append("; ");
        }

        return roleNames.toString();
    }
}


