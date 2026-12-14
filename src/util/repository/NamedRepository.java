package util.repository;

import category.Category;
import util.entity.NamedEntity;

public abstract class NamedRepository<T extends NamedEntity> extends BaseRepository<T> {

    public T findByName(String name) {

        return this.getStream()
                    .filter(instance -> instance.getName().equals(name))
                    .findFirst()
                    .orElse(null);
    }

    public boolean isNameUnique(String name) {
        return findByName(name) == null;
    }
}
