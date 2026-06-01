package controller;

import dao.HRDao;
import model.Employee;

import java.util.ArrayList;

public class HRController {

    private HRDao hrDao;

    public HRController() {
        hrDao = new HRDao();
    }

    public void addEmployee(Employee employee) {

        hrDao.addEmployee(employee);

    }

    public ArrayList<Employee> getAllEmployees() {

        return hrDao.getAllEmployees();

    }
}