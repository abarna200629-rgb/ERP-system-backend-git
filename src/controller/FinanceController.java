package controller;

import dao.FinanceDao;
import model.Finance;

import java.util.ArrayList;

public class FinanceController {

    FinanceDao dao =
            new FinanceDao();

    public void addFinance(Finance finance) {

        dao.addFinance(finance);
    }

    public ArrayList<Finance> getAllFinance() {

        return dao.getAllFinance();
    }

    public double getTotalProfit() {

        return dao.getTotalProfit();
    }
}