package util.repository;

public interface Repository<T> {

    void add(T instance);

    void remove(T instance);

}
