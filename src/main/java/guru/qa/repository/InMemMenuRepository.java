package guru.qa.repository;

import guru.qa.model.Pizza;

import java.util.List;
import java.util.Optional;

public class InMemMenuRepository implements MenuRepository {


    private final List<Pizza> menu = List.of(
        new Pizza("pepperoni", 850),
        new Pizza("margarita", 600)
    );

    @Override
    public List<Pizza> allMenu() {
        return menu;
    }

    @Override
    public Optional<Pizza> findByName(String pizzaName) {
        return allMenu().stream().filter(
            pizza -> pizza.getName().equals(pizzaName)
        ).findFirst();
    }
}
