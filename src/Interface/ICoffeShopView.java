package Interface;

import java.util.ArrayList;
import java.util.HashMap;

import messagesForUser.messageForUser;
import model.order;
import model.product;

public interface ICoffeShopView {
	int showMenuAndReturnUserOption(Runnable showMenu, messageForUser messageForUser);

    public void showMainMenu();

    public String askCustomerAndGetAnswer(String question);

    public void showAllOrders(ArrayList<order> mainOrderList);

    public void showOrderProducts(order order);

    public void showAllMenuProducts(HashMap<String,product> productMenu);

    public int askForOrderToDelete(ArrayList<order> deleteOrderList);
    
    public void showMessage(String msg);

    public void showMenubyType(ArrayList<product> menuProducts); 

}
