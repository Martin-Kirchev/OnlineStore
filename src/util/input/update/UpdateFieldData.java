package util.input.update;

public class UpdateFieldData {

    private final int id;
    private final String field;
    private final String value;

    public UpdateFieldData(int id, String field, String value) {
        this.id = id;
        this.field = field;
        this.value = value;
    }

    public int getID() {
        return id;
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }
}
