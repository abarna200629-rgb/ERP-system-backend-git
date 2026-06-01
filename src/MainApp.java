import model.User;

import view.AdminMenu;
import view.LoginView;
import view.HRView;
import view.FinanceView;
import view.SalesView;
import view.InventoryView;
import view.ProductionView;

public class MainApp {

    public static void main(String[] args) {

        LoginView loginView = new LoginView();

        User user = loginView.login();

        if (user == null) {
            System.out.println("Invalid Username or Password!");
            return;
        }

        System.out.println("\nLogin Successful!");
        System.out.println("Welcome : " + user.getUsername());
        System.out.println("Role : " + user.getRole());

        String role = user.getRole();

        switch (role) {

            case "ADMIN":
                AdminMenu.show();
                break;

            case "HR":
                new HRView().show();
                break;

            case "FINANCE":
                new FinanceView().show();
                break;

            case "SALES":
                new SalesView().show();
                break;

            case "INVENTORY":
                new InventoryView().show();
                break;

            case "PRODUCTION":
                new ProductionView().show();
                break;

            default:
                System.out.println("Role Not Found!");
        }
    }
}