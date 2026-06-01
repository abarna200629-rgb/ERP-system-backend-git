package dao;

import db.DBConnection;
import model.Sales;

import java.sql.*;
import java.util.ArrayList;

public class SalesDao {

    public void addSale(Sales sale) {

        try {

            Connection con =
                    DBConnection.getConnection();

            // Check whether product exists in inventory
            String checkSql =
                    "SELECT quantity FROM inventory WHERE LOWER(product_name)=LOWER(?)";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setString(1,
                    sale.getProductName());

            ResultSet rs =
                    checkPs.executeQuery();

            System.out.println(
                    "Entered Product = "
                    + sale.getProductName());

            if (!rs.next()) {

                System.out.println(
                        "DEBUG : Product Not Found");

                System.out.println(
                        "Product Not Found In Inventory!");

                return;
            }

            int stock =
                    rs.getInt("quantity");

            System.out.println(
                    "Available Stock = "
                    + stock);

            if (stock < sale.getQuantity()) {

                System.out.println(
                        "Insufficient Stock!");

                return;
            }

            // Insert sale
            String sql =
                    "INSERT INTO sales(customer_name,product_name,quantity,amount) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    sale.getCustomerName());

            ps.setString(2,
                    sale.getProductName());

            ps.setInt(3,
                    sale.getQuantity());

            ps.setDouble(4,
                    sale.getAmount());

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Sale Added Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public ArrayList<Sales> getAllSales() {

        ArrayList<Sales> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM sales");

            while (rs.next()) {

                Sales s =
                        new Sales();

                s.setSaleId(
                        rs.getInt("sale_id"));

                s.setCustomerName(
                        rs.getString("customer_name"));

                s.setProductName(
                        rs.getString("product_name"));

                s.setQuantity(
                        rs.getInt("quantity"));

                s.setAmount(
                        rs.getDouble("amount"));

                list.add(s);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}