package guru.qa.view;

import guru.qa.model.UserOrder;
import guru.qa.repository.OrderRepository;

public class CardUiImpl implements CardUi{

    private final OrderRepository orderRepository;
    private final PizzaUi pizzaUi;

    public CardUiImpl(OrderRepository orderRepository,PizzaUi pizzaUi) {
        this.pizzaUi = pizzaUi;
        this.orderRepository = orderRepository;
    }

    @Override
    public void printSummary(UserOrder userOrder) {
        pizzaUi.printOrderPrice(userOrder.totalPrice());
        pizzaUi.printOrders(orderRepository.findOrdersByUser(userOrder.getUser()).get());
    }
}
