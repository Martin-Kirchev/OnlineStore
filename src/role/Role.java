package role;

import util.entity.NamedEntity;

public class Role extends NamedEntity {

    public Role(int ID, String name) {

        this.setID(ID);
        this.setName(name);
    }

    @Override
    public String toString() {
        return String.format("Role id=%d, name=%s", getID(), getName());
    }

}
