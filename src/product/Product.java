package product;

import util.entity.NamedEntity;

public class Product extends NamedEntity {

    private String description;

    public Product(int id, String name, String description) {

        this.setID(id);
        this.setName(name);
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("Product #%d: %s%n%s", this.getID(), this.getName(), this.description);
    }
}
