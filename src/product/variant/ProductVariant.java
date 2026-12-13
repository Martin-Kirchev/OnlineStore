package product.variant;

import util.entity.BaseEntity;
import util.list.ErrorMessageList;
import util.status.LogicException;

import java.util.HashSet;
import java.util.Set;

public class ProductVariant extends BaseEntity {

    private int productId;
    private int quantity;
    private final Set<Pair> combinations;

    public ProductVariant(int id, int productId, int quantity) {

        this.setId(id);
        this.productId = productId;
        this.quantity = quantity;
        this.combinations = new HashSet<>();
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Set<Pair> getCombinations() {
        return combinations;
    }

    public void addCombination(int attributeID, int valueID) {

        if(! uniqueAttribute(attributeID))
            throw new LogicException(ErrorMessageList.productVariantHasAttribute(getId(), productId, attributeID));

        if(! combinations.add(new Pair(attributeID, valueID)))
            throw new LogicException(ErrorMessageList.addNotPossible("Combination", "Product variant", getId()));
    }

    public void removeCombination(int attributeID, int valueID) {

        if(! combinations.remove(new Pair(attributeID, valueID)))
            throw new LogicException(ErrorMessageList.removeNotPossible("Combination", "Product variant", getId()));
    }

    public boolean hasCombination(int attributeID, int valueID) {

       return combinations.contains(new Pair(attributeID, valueID));
    }

    private boolean uniqueAttribute(int attributeID) {
        return combinations.stream().filter(combination -> combination.attributeID() == attributeID).findAny().isEmpty();
    }
}
