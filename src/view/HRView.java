package view;

import controller.HRController;
import model.Employee;

import java.util.Scanner;

public class HRView {

    Scanner sc = new Scanner(System.in);

    public void show() {

        HRController controller =
                new HRController();

        int choice;

        do {

            System.out.println("\n===== HR MODULE =====");

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Exit");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    Employee emp =
                            new Employee();

                    System.out.print("Name : ");
                    emp.setEmpName(sc.next());

                    System.out.print("Department : ");
                    emp.setDepartment(sc.next());

                    System.out.print("Salary : ");
                    emp.setSalary(sc.nextDouble());

                    System.out.print("Attendance : ");
                    emp.setAttendance(sc.nextInt());

                    controller.addEmployee(emp);

                    break;

                case 2:

                    controller.getAllEmployees()
                            .forEach(e ->
                                    System.out.println(
                                            e.getEmpId()+" "
                                            +e.getEmpName()+" "
                                            +e.getDepartment()+" "
                                            +e.getSalary()));

                    break;
            }

        } while(choice != 3);
    }
}
