package util.repository;

import util.entity.BaseEntity;
import util.list.ErrorMessageList;

import java.util.LinkedList;
import java.util.stream.Stream;

public abstract class BaseRepository<T extends BaseEntity> {

    private final LinkedList<T> repository = new LinkedList<>();

    public void add(T instance) {

        if(! repository.add(instance))
            throw new RuntimeException(ErrorMessageList.repositoryAddFailed(instance.getClass().getSimpleName(), instance.getId()));
    }

    public void remove(T instance) {

        if(! repository.remove(instance))
            throw new RuntimeException(ErrorMessageList.repositoryRemoveFailed(instance.getClass().getSimpleName(), instance.getId()));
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
