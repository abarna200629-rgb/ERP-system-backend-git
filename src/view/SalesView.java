package view;

import controller.SalesController;
import model.Sales;

import java.util.Scanner;

public class SalesView {

    Scanner sc = new Scanner(System.in);

    public void show() {

        SalesController controller =
                new SalesController();

        int choice;

        do {

            System.out.println("\n===== SALES MODULE =====");
            System.out.println("1. Add Sale");
            System.out.println("2. View Sales");
            System.out.println("3. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    Sales sale = new Sales();

                    System.out.print("Customer Name : ");
                    sale.setCustomerName(sc.nextLine());

                    System.out.print("Product Name : ");
                    sale.setProductName(sc.nextLine());

                    System.out.print("Quantity : ");
                    sale.setQuantity(sc.nextInt());

                    System.out.print("Amount : ");
                    sale.setAmount(sc.nextDouble());

                    controller.addSale(sale);

                    break;

                case 2:

                    System.out.println("\n===== SALES RECORDS =====");

                    controller.getAllSales()
                            .forEach(s ->
                                    System.out.println(
                                            s.getSaleId()
                                                    + " | "
                                                    + s.getCustomerName()
                                                    + " | "
                                                    + s.getProductName()
                                                    + " | "
                                                    + s.getQuantity()
                                                    + " | "
                                                    + s.getAmount()));

                    break;

                case 3:

                    System.out.println("Exiting Sales Module...");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 3);
    }
}