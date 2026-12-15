package role;

import user.UserRepository;
import util.list.RegexList;
import util.result.Result;


public class RoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final RoleValidator roleValidator;

    public RoleService(RoleRepository roleRepository, UserRepository userRepository, RoleValidator roleValidator) {

        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.roleValidator = roleValidator;
    }

    public Result createRole(Role role) {

        if (! roleValidator.validate(role))
            return Result.failed("Invalid role data.");

        if (! roleRepository.isUnique(role))
            return Result.failed("A role with this name already exists.");

        roleRepository.add(role);

        return Result.successful("Role created successfully.");
    }

    public Result deleteRole(int roleID) {

        Role role = roleRepository.findByID(roleID);
        if (role == null)
            return Result.failed("Role doesn't exist.");

        roleRepository.remove(role);
        userRepository.removeRoleID(roleID);

        return Result.successful("Role deleted successfully.");
    }

    public Result updateRole(int roleID, String field, String value) {

        Role role = roleRepository.findByID(roleID);
        if (role == null)
            return Result.failed("Role was not found.");

        return switch (field) {

            case "name" -> updateRoleName(role, value);

            default -> Result.failed("Unknown role field.");
        };
    }

    public Result viewRole(int roleID) {

        Role role = roleRepository.findByID(roleID);
        if (role == null)
            return Result.failed("Role was not found.");

        return Result.successful("Role details loaded.", role.toString());
    }

    private Result updateRoleName(Role role, String value) {

        if (! roleValidator.validateField(value, RegexList.baseName))
            return Result.failed("Invalid name.");

        Role roleWithName = roleRepository.findByName(value);
        if (roleWithName != null && roleWithName != role)
            return Result.failed("Name is not unique");

        role.setName(value);
        return Result.successful("Name updated successfully.");
    }

}


