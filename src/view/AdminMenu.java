package view;

import java.util.Scanner;

public class AdminMenu {

    public static void show() {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. HR Module");
            System.out.println("2. Finance Module");
            System.out.println("3. Sales Module");
            System.out.println("4. Inventory Module");
            System.out.println("5. Production Module");
            System.out.println("6. Logout");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    new HRView().show();
                    break;

                case 2:
                    new FinanceView().show();
                    break;

                case 3:
                    new SalesView().show();
                    break;

                case 4:
                    new InventoryView().show();
                    break;

                case 5:
                    new ProductionView().show();
                    break;

                case 6:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}