package role;

import util.entity.NamedEntity;

public class Role extends NamedEntity {

    public Role(String name) {

        this.setName(name);
    }

    @Override
    public String toString() {

        return String.format("Role id=%d, name=%s", getId(), getName());
    }

}
