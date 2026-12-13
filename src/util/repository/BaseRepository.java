package util.repository;

import util.entity.BaseEntity;
import util.list.ErrorMessageList;

import java.util.LinkedList;
import java.util.stream.Stream;

public abstract class BaseRepository<T extends BaseEntity> {

    private final LinkedList<T> repository = new LinkedList<>();

    public boolean add(T instance) {
        return repository.add(instance);
    }

    public boolean remove(int ID) {
        return repository.removeIf(instance -> instance.getId() == ID);
    }

    public LinkedList<T> getRepository() {
        return repository;
    }

    protected Stream<T> getStream() {
        return repository.stream();
    }

    public T findById(int id) {

        return repository.stream()
                .filter(instance -> instance.getId() == id)
                .findFirst()
                .orElse(null);
    }

}
