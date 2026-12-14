package product.variant.combinations;

public class ProductVariantCombination {

    private int variantID;
    private int attributeID;
    private int valueID;

    public ProductVariantCombination(int variantID, int attributeID, int valueID) {

        this.variantID = variantID;
        this.attributeID = attributeID;
        this.valueID = valueID;
    }

    public int getVariantID() {
        return variantID;
    }

    public void setVariantID(int variantID) {
        this.variantID = variantID;
    }

    public int getAttributeID() {
        return attributeID;
    }

    public void setAttributeID(int attributeID) {
        this.attributeID = attributeID;
    }

    public int getValueID() {
        return valueID;
    }

    public void setValueID(int valueID) {
        this.valueID = valueID;
    }
}
