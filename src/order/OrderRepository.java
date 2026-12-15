package order;

import util.repository.BaseRepository;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class OrderRepository extends BaseRepository<Order> {

    public LinkedList<Order> findUserOrders(int userID) {

        LinkedList<Order> userOrders = this.getStream()
                                            .filter(order -> order.getUserID() == userID)
                                            .collect(Collectors.toCollection(LinkedList::new));

        return userOrders.isEmpty() ? null : userOrders;
    }

    public void removeUserID(int userID) {

        LinkedList<Order> userOrders = findUserOrders(userID);
        if (userOrders == null)
            return;

        userOrders.forEach(order -> order.setUserID(-1));
    }

}
