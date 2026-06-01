package view;

import controller.LoginController;
import model.User;

import java.util.Scanner;

public class LoginView {

    Scanner sc = new Scanner(System.in);

    public User login() {

        LoginController controller =
                new LoginController();

        System.out.println("===== ERP LOGIN =====");

        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        return controller.login(
                username,
                password
        );
    }
}