package payment;

import util.entity.NamedEntity;

public class Payment extends NamedEntity {

    String type;
    String status;
    Double price;

    public Payment(int ID, String type, String status, Double price) {

        this.setID(ID);
        this.type = type;
        this.status = status;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s", type, status, price);
    }

}
