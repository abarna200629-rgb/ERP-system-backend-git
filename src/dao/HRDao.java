package dao;

import db.DBConnection;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;

public class HRDao {

    public void addEmployee(Employee emp) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
              "INSERT INTO employees(emp_name,department,salary,attendance) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());
            ps.setInt(4, emp.getAttendance());

            ps.executeUpdate();

            System.out.println("Employee Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> list =
                new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM employees");

            while (rs.next()) {

                Employee emp =
                        new Employee();

                emp.setEmpId(rs.getInt("emp_id"));
                emp.setEmpName(rs.getString("emp_name"));
                emp.setDepartment(rs.getString("department"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setAttendance(rs.getInt("attendance"));

                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}