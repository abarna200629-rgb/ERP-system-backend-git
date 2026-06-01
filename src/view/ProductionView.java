package view;

import controller.ProductionController;
import model.Production;

import java.util.Scanner;

public class ProductionView {

    Scanner sc = new Scanner(System.in);

    public void show() {

        ProductionController controller =
                new ProductionController();

        int choice;

        do {

            System.out.println("\n===== PRODUCTION MODULE =====");

            System.out.println("1. Add Production");
            System.out.println("2. View Production");
            System.out.println("3. Exit");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    Production production =
                            new Production();

                    System.out.print("Product Name : ");
                    production.setProductName(sc.next());

                    System.out.print("Units Produced : ");
                    production.setUnitsProduced(sc.nextInt());

                    controller.addProduction(production);

                    break;

                case 2:

                    controller.getAllProduction()
                            .forEach(p ->
                                    System.out.println(
                                            p.getProductionId()+" "
                                            +p.getProductName()+" "
                                            +p.getUnitsProduced()));

                    break;
            }

        } while(choice != 3);
    }
}