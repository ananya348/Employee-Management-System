package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.employee.model.Employee;
import com.employee.util.DBConnection;

public class EmployeeDAO {

    // =====================================================
    // 1. ADD EMPLOYEE
    // =====================================================

    public boolean addEmployee(Employee employee) {

        String sql =
                "INSERT INTO employees "
                + "(name, email, phone, department_id, joining_date, salary) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getPhone());
            statement.setInt(4, employee.getDepartmentId());
            statement.setString(5, employee.getJoiningDate());
            statement.setDouble(6, employee.getSalary());

            int rows = statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =====================================================
    // 2. VIEW ALL EMPLOYEES
    // =====================================================

    public void viewAllEmployees() {

        String sql =
                "SELECT e.employee_id, e.name, e.email, e.phone, "
                + "d.department_name, e.joining_date, e.salary "
                + "FROM employees e "
                + "LEFT JOIN departments d "
                + "ON e.department_id = d.department_id "
                + "ORDER BY e.employee_id";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet resultSet =
                    statement.executeQuery();

            System.out.println("\n==========================================================================");
            System.out.println("                         ALL EMPLOYEES");
            System.out.println("==========================================================================");

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println(
                        "ID       : "
                        + resultSet.getInt("employee_id")
                );

                System.out.println(
                        "Name     : "
                        + resultSet.getString("name")
                );

                System.out.println(
                        "Email    : "
                        + resultSet.getString("email")
                );

                System.out.println(
                        "Phone    : "
                        + resultSet.getString("phone")
                );

                System.out.println(
                        "Department: "
                        + resultSet.getString("department_name")
                );

                System.out.println(
                        "Joining  : "
                        + resultSet.getString("joining_date")
                );

                System.out.println(
                        "Salary   : ₹"
                        + resultSet.getDouble("salary")
                );

                System.out.println(
                        "--------------------------------------------------------------------------"
                );
            }

            if (!found) {
                System.out.println("No employees found.");
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // =====================================================
    // 3. SEARCH EMPLOYEE
    // =====================================================

    public void searchEmployee(int employeeId) {

        String sql =
                "SELECT e.employee_id, e.name, e.email, e.phone, "
                + "d.department_name, e.joining_date, e.salary "
                + "FROM employees e "
                + "LEFT JOIN departments d "
                + "ON e.department_id = d.department_id "
                + "WHERE e.employee_id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            ResultSet resultSet =
                    statement.executeQuery();

            if (resultSet.next()) {

                System.out.println("\n======================================");
                System.out.println("          EMPLOYEE DETAILS");
                System.out.println("======================================");

                System.out.println(
                        "Employee ID : "
                        + resultSet.getInt("employee_id")
                );

                System.out.println(
                        "Name        : "
                        + resultSet.getString("name")
                );

                System.out.println(
                        "Email       : "
                        + resultSet.getString("email")
                );

                System.out.println(
                        "Phone       : "
                        + resultSet.getString("phone")
                );

                System.out.println(
                        "Department  : "
                        + resultSet.getString("department_name")
                );

                System.out.println(
                        "Joining Date: "
                        + resultSet.getString("joining_date")
                );

                System.out.println(
                        "Salary      : ₹"
                        + resultSet.getDouble("salary")
                );

                System.out.println("======================================");

            } else {

                System.out.println(
                        "Employee with ID "
                        + employeeId
                        + " not found."
                );
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // =====================================================
    // 4. UPDATE EMPLOYEE
    // =====================================================

    public boolean updateEmployee(
            int employeeId,
            String name,
            String email,
            String phone,
            int departmentId,
            String joiningDate,
            double salary) {

        String sql =
                "UPDATE employees SET "
                + "name = ?, "
                + "email = ?, "
                + "phone = ?, "
                + "department_id = ?, "
                + "joining_date = ?, "
                + "salary = ? "
                + "WHERE employee_id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, phone);
            statement.setInt(4, departmentId);
            statement.setString(5, joiningDate);
            statement.setDouble(6, salary);
            statement.setInt(7, employeeId);

            int rows =
                    statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =====================================================
    // 5. DELETE EMPLOYEE
    // =====================================================

    public boolean deleteEmployee(int employeeId) {

        String sql =
                "DELETE FROM employees "
                + "WHERE employee_id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            int rows =
                    statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}