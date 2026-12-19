package util.input.create;

public class CreateInput<T> {

    private final T data;

    public CreateInput(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }
}
