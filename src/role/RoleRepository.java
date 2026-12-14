package role;

import util.repository.NamedRepository;

import java.util.Set;

public class RoleRepository extends NamedRepository<Role> {

    public String getRolesToString(Set<Integer> roleIds) {

        return roleIds.stream().map(roleId -> String.format("%s \n", findById(roleId).getName())).toString();
    }

    @Override
    public boolean isUnique(Role role) {
        return findByName(role.getName()) == null;
    }

}
