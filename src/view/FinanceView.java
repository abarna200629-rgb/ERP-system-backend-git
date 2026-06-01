package view;

import controller.FinanceController;
import model.Finance;

import java.util.Scanner;

public class FinanceView {

    Scanner sc = new Scanner(System.in);

    public void show() {

        FinanceController controller =
                new FinanceController();

        int choice;

        do {

            System.out.println("\n===== FINANCE MODULE =====");
            System.out.println("1. Add Record");
            System.out.println("2. View Records");
            System.out.println("3.view total profit");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch(choice) {

                case 1:

                    Finance finance = new Finance();

                    System.out.print("Description : ");
                    finance.setDescription(sc.nextLine());

                    System.out.print("Amount : ");

                    while (!sc.hasNextDouble()) {
                        System.out.println("Please enter a valid number!");
                        sc.next();
                    }

                    finance.setAmount(sc.nextDouble());

                    sc.nextLine(); // buffer clear

                    controller.addFinance(finance);

                    System.out.println("Record Added Successfully!");

                    break;

                case 2:

                    System.out.println("\n===== FINANCE RECORDS =====");

                    controller.getAllFinance()
                            .forEach(f ->
                                    System.out.println(
                                            f.getFinanceId() + " | " +
                                            f.getDescription() + " | " +
                                            f.getAmount()));

                    break;
                case 3:
                     System.out.println(
                            "\nTotal Profit : ₹"
                                    +controller.getTotalProfit());

                    break;


                case 4:

                    System.out.println("Exiting Finance Module...");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 4);
    }
}