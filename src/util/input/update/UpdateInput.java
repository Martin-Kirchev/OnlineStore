package util.input.update;

public class UpdateInput<T> {

    private final int id;
    private final T changes;

    public UpdateInput(int id, T changes) {

        this.id = id;
        this.changes = changes;
    }

    public int getID() {
        return id;
    }

    public T getChanges() {
        return changes;
    }
}
