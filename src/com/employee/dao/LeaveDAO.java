package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.employee.model.Leave;
import com.employee.util.DBConnection;

public class LeaveDAO {

    // =====================================================
    // 1. CHECK EMPLOYEE EXISTS
    // =====================================================

    public boolean employeeExists(int employeeId) {

        String sql = "SELECT employee_id FROM employees WHERE employee_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            ResultSet resultSet = statement.executeQuery();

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


    // =====================================================
    // 2. APPLY FOR LEAVE
    // =====================================================

    public boolean applyLeave(Leave leave) {

        String sql =
                "INSERT INTO leaves " +
                "(employee_id, leave_type, start_date, end_date, reason, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, leave.getEmployeeId());
            statement.setString(2, leave.getLeaveType());
            statement.setString(3, leave.getStartDate());
            statement.setString(4, leave.getEndDate());
            statement.setString(5, leave.getReason());
            statement.setString(6, leave.getStatus());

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
    // 3. VIEW ALL LEAVES
    // =====================================================

    public void viewAllLeaves() {

        String sql =
                "SELECT l.leave_id, l.employee_id, e.name, " +
                "l.leave_type, l.start_date, l.end_date, " +
                "l.reason, l.status " +
                "FROM leaves l " +
                "JOIN employees e " +
                "ON l.employee_id = e.employee_id " +
                "ORDER BY l.leave_id";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            System.out.println();
            System.out.println("==================================================================");
            System.out.println("                     LEAVE RECORDS");
            System.out.println("==================================================================");

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println("Leave ID    : "
                        + resultSet.getInt("leave_id"));

                System.out.println("Employee ID : "
                        + resultSet.getInt("employee_id"));

                System.out.println("Employee    : "
                        + resultSet.getString("name"));

                System.out.println("Leave Type  : "
                        + resultSet.getString("leave_type"));

                System.out.println("Start Date  : "
                        + resultSet.getString("start_date"));

                System.out.println("End Date    : "
                        + resultSet.getString("end_date"));

                System.out.println("Reason      : "
                        + resultSet.getString("reason"));

                System.out.println("Status      : "
                        + resultSet.getString("status"));

                System.out.println("------------------------------------------------------------------");
            }

            if (!found) {
                System.out.println("No leave records found.");
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // =====================================================
    // 4. VIEW EMPLOYEE LEAVES
    // =====================================================

    public void viewEmployeeLeaves(int employeeId) {

        String sql =
                "SELECT l.leave_id, e.name, l.leave_type, " +
                "l.start_date, l.end_date, l.reason, l.status " +
                "FROM leaves l " +
                "JOIN employees e " +
                "ON l.employee_id = e.employee_id " +
                "WHERE l.employee_id = ? " +
                "ORDER BY l.start_date DESC";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            ResultSet resultSet = statement.executeQuery();

            System.out.println();
            System.out.println("==================================================");
            System.out.println("                 EMPLOYEE LEAVES");
            System.out.println("==================================================");

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println("Leave ID   : "
                        + resultSet.getInt("leave_id"));

                System.out.println("Employee   : "
                        + resultSet.getString("name"));

                System.out.println("Leave Type : "
                        + resultSet.getString("leave_type"));

                System.out.println("Start Date : "
                        + resultSet.getString("start_date"));

                System.out.println("End Date   : "
                        + resultSet.getString("end_date"));

                System.out.println("Reason     : "
                        + resultSet.getString("reason"));

                System.out.println("Status     : "
                        + resultSet.getString("status"));

                System.out.println("--------------------------------------------------");
            }

            if (!found) {
                System.out.println("No leaves found for this employee.");
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // =====================================================
    // 5. APPROVE LEAVE
    // =====================================================

    public boolean approveLeave(int leaveId) {

        return updateLeaveStatus(leaveId, "APPROVED");
    }


    // =====================================================
    // 6. REJECT LEAVE
    // =====================================================

    public boolean rejectLeave(int leaveId) {

        return updateLeaveStatus(leaveId, "REJECTED");
    }


    // =====================================================
    // 7. UPDATE LEAVE STATUS
    // =====================================================

    private boolean updateLeaveStatus(
            int leaveId,
            String status) {

        String sql =
                "UPDATE leaves " +
                "SET status = ? " +
                "WHERE leave_id = ?";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, status);
            statement.setInt(2, leaveId);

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
    // 8. CANCEL LEAVE
    // =====================================================

    public boolean cancelLeave(int leaveId) {

        String sql =
                "DELETE FROM leaves " +
                "WHERE leave_id = ? " +
                "AND status = 'PENDING'";

        try {

            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, leaveId);

            int rows = statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}