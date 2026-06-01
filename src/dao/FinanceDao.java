package dao;

import db.DBConnection;
import model.Finance;

import java.sql.*;
import java.util.ArrayList;

public class FinanceDao {

    public void addFinance(Finance finance) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
              "INSERT INTO finance(description,amount,tax) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    finance.getDescription());

            ps.setDouble(2,
                    finance.getAmount());

            ps.setDouble(3,
                    finance.getTax());

            ps.executeUpdate();

            System.out.println("Finance Record Added");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public ArrayList<Finance> getAllFinance() {

        ArrayList<Finance> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM finance");

            while (rs.next()) {

                Finance f =
                        new Finance();

                f.setFinanceId(
                        rs.getInt("finance_id"));

                f.setDescription(
                        rs.getString("description"));

                f.setAmount(
                        rs.getDouble("amount"));

                f.setTax(
                        rs.getDouble("tax"));

                list.add(f);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // NEW METHOD
    public double getTotalProfit() {

        double profit = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                    "SELECT total_profit FROM company_profit WHERE profit_id = 1");

            if(rs.next()) {

                profit =
                        rs.getDouble("total_profit");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return profit;
    }
}