package order;

import util.entity.BaseEntity;

public class Order extends BaseEntity {

    int userID;
    String timestamp;
    int paymentID;

    public Order(int id, int userID, String timestamp, int paymentID) {

        this.setID(id);
        this.userID = userID;
        this.timestamp = timestamp;
        this.paymentID = paymentID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(int paymentID) {
        this.paymentID = paymentID;
    }

    @Override
    public String toString() {
        return String.format("Order #%d%nTimestamp: %s", getID(), timestamp);
    }

}
