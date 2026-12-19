package util.input.update;

public class UpdateFieldData {

    private final String field;
    private final String value;

    public UpdateFieldData(String field, String value) {
        this.field = field;
        this.value = value;
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }
}
