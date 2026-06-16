package guru.qa.repository;

import guru.qa.model.User;
import guru.qa.model.UserOrder;

import java.util.*;

public class InMemOrderRepository implements OrderRepository {

    private final Map<String, List<UserOrder>> orders = new HashMap<>();

    @Override
    public Optional<List<UserOrder>> findOrdersByUser(User user) {
        return Optional.ofNullable(orders.get(user.getUsername())
        );
    }

    @Override
    public void saveOrder(UserOrder order) {

        String username = order.getUser().getUsername();
        List<UserOrder> userOrders = orders.get(username);
        if (userOrders == null) {
            orders.put(username, new ArrayList<>(List.of(order)));
        } else  {
            userOrders.add(order);
            orders.put(username, userOrders);
        }
    }
}
