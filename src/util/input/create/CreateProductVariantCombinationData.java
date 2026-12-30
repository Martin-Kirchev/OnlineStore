package util.input.create;

public class CreateProductVariantCombinationData {

    private final String attributeName;
    private final String valueName;

    public CreateProductVariantCombinationData(String attributeName, String valueName) {
        this.attributeName = attributeName;
        this.valueName = valueName;
    }

    public String getAttributeName() {
        return attributeName;
    }

    public String getValueName() {
        return valueName;
    }
}
