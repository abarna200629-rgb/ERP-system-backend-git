package view;

import controller.InventoryController;
import model.Inventory;

import java.util.Scanner;

public class InventoryView {

    Scanner sc = new Scanner(System.in);

    public void show() {

        InventoryController controller =
                new InventoryController();

        int choice;

        do {

            System.out.println("\n===== INVENTORY MODULE =====");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Exit");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    Inventory inventory =
                            new Inventory();

                    System.out.print("Product Name : ");
                    inventory.setProductName(sc.next());

                    System.out.print("Quantity : ");
                    inventory.setQuantity(sc.nextInt());

                    System.out.print("Warehouse : ");
                    inventory.setWarehouse(sc.next());

                    controller.addProduct(inventory);

                    break;

                case 2:

                    controller.getAllProducts()
                            .forEach(i ->
                                    System.out.println(
                                            i.getProductId()+" "
                                            +i.getProductName()+" "
                                            +i.getQuantity()));

                    break;
            }

        } while(choice != 3);
    }
}