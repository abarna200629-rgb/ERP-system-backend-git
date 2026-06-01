package dao;

import db.DBConnection;
import model.Inventory;

import java.sql.*;
import java.util.ArrayList;

public class InventoryDao {

    public void addProduct(Inventory inv) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
             "INSERT INTO inventory(product_name,quantity,warehouse) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    inv.getProductName());

            ps.setInt(2,
                    inv.getQuantity());

            ps.setString(3,
                    inv.getWarehouse());

            ps.executeUpdate();

            System.out.println("Product Added");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public ArrayList<Inventory> getAllProducts() {

        ArrayList<Inventory> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM inventory");

            while (rs.next()) {

                Inventory i =
                        new Inventory();

                i.setProductId(
                        rs.getInt("product_id"));

                i.setProductName(
                        rs.getString("product_name"));

                i.setQuantity(
                        rs.getInt("quantity"));

                i.setWarehouse(
                        rs.getString("warehouse"));

                list.add(i);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}