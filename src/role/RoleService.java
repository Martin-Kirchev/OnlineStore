package role;

import user.UserService;
import util.input.update.UpdateFieldData;
import util.list.RegexList;
import util.result.Result;
import util.service.BaseService;


public class RoleService extends BaseService<Role, Role, UpdateFieldData> {

    private final RoleRepository roleRepository;
    private final RoleValidator roleValidator;
    private final UserService userService;

    public RoleService(RoleRepository roleRepository, RoleValidator roleValidator, UserService userService) {

        super(roleRepository, roleValidator);

        this.roleRepository = roleRepository;
        this.roleValidator = roleValidator;
        this.userService = userService;
    }

    public Result viewRole(int roleID) {

        Role role = roleRepository.findByID(roleID);
        if (role == null)
            return Result.failed("Role was not found.");

        return Result.successful("Role details loaded.", role.toString());
    }

    @Override
    protected Role createInstance(Role data) {
        return data;
    }

    @Override
    protected Result validateRelatedReferences(Role role, Role data) {
        return Result.successful("Role has no related references to validate.");
    }

    @Override
    protected Result addRelatedInformation(Role role, Role data) {
        return Result.successful("Role has no related information to add.");
    }

    @Override
    protected Result deleteRelatedInformation(Role role) {

        userService.removeRoleFromUsers(role.getID());

        return Result.successful("Role assignments removed.");
    }

    @Override
    protected Result updateInstance(Role role, UpdateFieldData changes) {

        return switch (changes.getField()) {

            case "name" -> updateRoleName(role, changes.getValue());

            default -> Result.failed("Unknown role field.");
        };
    }

    public Role findRoleByID(int roleID) {
        return roleRepository.findByID(roleID);
    }

    public String findRoleName(int roleID) {

        Role role = findRoleByID(roleID);

        return role == null ? null : role.getName();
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


