package model;

public class Employee {

    private int empId;
    private String empName;
    private String department;
    private double salary;
    private int attendance;

    public Employee() {
    }

    public Employee(int empId,
                    String empName,
                    String department,
                    double salary,
                    int attendance) {

        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
        this.attendance = attendance;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }
}