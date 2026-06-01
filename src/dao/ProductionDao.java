package dao;

import db.DBConnection;
import model.Production;

import java.sql.*;
import java.util.ArrayList;

public class ProductionDao {

    public void addProduction(
            Production production) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
             "INSERT INTO production(product_name,units_produced) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    production.getProductName());

            ps.setInt(2,
                    production.getUnitsProduced());

            ps.executeUpdate();

            System.out.println("Production Added");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public ArrayList<Production> getAllProduction() {

        ArrayList<Production> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM production");

            while (rs.next()) {

                Production p =
                        new Production();

                p.setProductionId(
                        rs.getInt("production_id"));

                p.setProductName(
                        rs.getString("product_name"));

                p.setUnitsProduced(
                        rs.getInt("units_produced"));

                list.add(p);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}
