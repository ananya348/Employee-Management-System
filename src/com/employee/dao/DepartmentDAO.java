package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.employee.util.DBConnection;

public class DepartmentDAO {

    // Get department name by ID
    public String getDepartmentName(int departmentId) {

        String sql = "SELECT department_name FROM departments "
                   + "WHERE department_id = ?";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, departmentId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                String name =
                        resultSet.getString("department_name");

                resultSet.close();
                statement.close();
                connection.close();

                return name;
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Unknown";
    }


    // Display all departments
    public void viewDepartments() {

        String sql = "SELECT * FROM departments";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet resultSet =
                    statement.executeQuery();

            System.out.println("\n---------- DEPARTMENTS ----------");

            while (resultSet.next()) {

                System.out.println(
                        resultSet.getInt("department_id")
                        + ". "
                        + resultSet.getString("department_name")
                );
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Check whether department exists
    public boolean departmentExists(int departmentId) {

        String sql =
                "SELECT department_id FROM departments "
                + "WHERE department_id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, departmentId);

            ResultSet resultSet =
                    statement.executeQuery();

            boolean exists = resultSet.next();

            resultSet.close();
            statement.close();
            connection.close();

            return exists;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}