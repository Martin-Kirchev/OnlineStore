package role;

import util.validator.BaseValidator;
import util.list.RegexList;

public class RoleValidator extends BaseValidator<Role> {

    @Override
    public boolean validate(Role role) {

        return isNotNull(role) &&
                validateField(role.getName(), RegexList.baseName);
    }
}
