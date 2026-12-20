package util.validator;

public interface Validator<T> {

    boolean validate(T instance);

}
