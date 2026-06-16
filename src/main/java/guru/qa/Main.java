package guru.qa;

import guru.qa.model.User;
import guru.qa.model.UserOrder;
import guru.qa.repository.*;
import guru.qa.view.*;


public class Main {
    public static void main(String[] args) {

        UserRepository userRepository = new InMemUserRepository();
        MenuRepository menuRepository = new InMemMenuRepository();
        OrderRepository orderRepository = new InMemOrderRepository();

        ///PizzaUi pizzaUi = new PizzaConsoleUi();
        PizzaUi pizzaUi = new PizzaSwingUi();

        LoginUi loginUi = new LoginUiImpl(
            userRepository,
            pizzaUi
        );

        MenuUi menuUi = new MenuUiImpl(
            menuRepository,
            orderRepository,
            pizzaUi
        );

        CardUi cardUi = new CardUiImpl(
            orderRepository,
            pizzaUi
        );

        User user = loginUi.doLogin();
        UserOrder order = menuUi.doOrder(user);
        cardUi.printSummary(order);

    }
}