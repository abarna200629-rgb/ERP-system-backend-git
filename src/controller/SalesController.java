package controller;

import dao.SalesDao;
import model.Sales;

import java.util.ArrayList;

public class SalesController {

    private SalesDao salesDao;

    public SalesController() {
        salesDao = new SalesDao();
    }

    public void addSale(Sales sale) {

        salesDao.addSale(sale);

    }

    public ArrayList<Sales> getAllSales() {

        return salesDao.getAllSales();

    }
}