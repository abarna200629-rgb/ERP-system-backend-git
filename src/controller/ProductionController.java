package controller;

import dao.ProductionDao;
import model.Production;

import java.util.ArrayList;

public class ProductionController {

    private ProductionDao productionDao;

    public ProductionController() {
        productionDao = new ProductionDao();
    }

    public void addProduction(Production production) {

        productionDao.addProduction(production);

    }

    public ArrayList<Production> getAllProduction() {

        return productionDao.getAllProduction();

    }
}