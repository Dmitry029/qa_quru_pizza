package guru.qa.view;

import guru.qa.model.Pizza;
import guru.qa.model.UserOrder;

import javax.swing.*;
import java.util.List;

public class PizzaSwingUi implements PizzaUi {
    @Override
    public String askUsername() {
        return JOptionPane.showInputDialog("Please enter your username: ");
    }

    @Override
    public String askPassword() {
        return JOptionPane.showInputDialog("Please enter your password: ");
    }

    @Override
    public void showError(String message) {
        JOptionPane.showMessageDialog(
            null,
            message,
            "error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    @Override
    public void printMenu(List<Pizza> menu) {
        JOptionPane.showMessageDialog(
            null,
            menu,
            "Menu",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public String pickPizza() {
        return JOptionPane.showInputDialog("Please Pick pizza: ");
    }

    @Override
    public boolean isContinue() {
        return JOptionPane.showConfirmDialog(
            null,
            "Would you like to continue? [y/n]",
            "Continue?",
            JOptionPane.YES_NO_OPTION
        ) == 0;
    }

    @Override
    public void printOrderPrice(int orderPrice) {
        JOptionPane.showMessageDialog(
            null,
            orderPrice,
            "Order Price",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public void printOrders(List<UserOrder> orders) {
        JOptionPane.showMessageDialog(
            null,
            orders,
            "Orders",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
