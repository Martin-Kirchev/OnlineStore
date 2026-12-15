package role;

import util.repository.NamedRepository;

public class RoleRepository extends NamedRepository<Role> {

    @Override
    public boolean isUnique(Role role) {
        return findByName(role.getName()) == null;
    }

}
