package controller;

import dao.InventoryDao;
import model.Inventory;

import java.util.ArrayList;

public class InventoryController {

    private InventoryDao inventoryDao;

    public InventoryController() {
        inventoryDao = new InventoryDao();
    }

    public void addProduct(Inventory inventory) {

        inventoryDao.addProduct(inventory);

    }

    public ArrayList<Inventory> getAllProducts() {

        return inventoryDao.getAllProducts();

    }
}
