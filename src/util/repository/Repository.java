package util.repository;

import java.util.LinkedList;

public interface Repository<T> {

    void add(T instance);

    void remove(T instance);

}
