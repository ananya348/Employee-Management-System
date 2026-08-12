package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.employee.model.Attendance;
import com.employee.util.DBConnection;

public class AttendanceDAO {


    // =====================================================
    // 1. MARK ATTENDANCE
    // =====================================================

    public boolean markAttendance(Attendance attendance) {

        String sql =
                "INSERT INTO attendance "
                + "(employee_id, attendance_date, status) "
                + "VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(
                    1,
                    attendance.getEmployeeId()
            );

            statement.setString(
                    2,
                    attendance.getAttendanceDate()
            );

            statement.setString(
                    3,
                    attendance.getStatus()
            );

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
    // 2. VIEW ALL ATTENDANCE
    // =====================================================

    public void viewAllAttendance() {

        String sql =
                "SELECT a.attendance_id, "
                + "a.employee_id, "
                + "e.name, "
                + "a.attendance_date, "
                + "a.status "
                + "FROM attendance a "
                + "JOIN employees e "
                + "ON a.employee_id = e.employee_id "
                + "ORDER BY a.attendance_date DESC";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet resultSet =
                    statement.executeQuery();

            System.out.println("\n");
            System.out.println(
                    "=============================================================="
            );

            System.out.println(
                    "                    ATTENDANCE RECORDS"
            );

            System.out.println(
                    "=============================================================="
            );

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println(
                        "Attendance ID : "
                        + resultSet.getInt("attendance_id")
                );

                System.out.println(
                        "Employee ID   : "
                        + resultSet.getInt("employee_id")
                );

                System.out.println(
                        "Employee      : "
                        + resultSet.getString("name")
                );

                System.out.println(
                        "Date          : "
                        + resultSet.getString("attendance_date")
                );

                System.out.println(
                        "Status        : "
                        + resultSet.getString("status")
                );

                System.out.println(
                        "--------------------------------------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No attendance records found."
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
    // 3. VIEW EMPLOYEE ATTENDANCE
    // =====================================================

    public void viewEmployeeAttendance(int employeeId) {

        String sql =
                "SELECT a.attendance_id, "
                + "e.name, "
                + "a.attendance_date, "
                + "a.status "
                + "FROM attendance a "
                + "JOIN employees e "
                + "ON a.employee_id = e.employee_id "
                + "WHERE a.employee_id = ? "
                + "ORDER BY a.attendance_date DESC";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            ResultSet resultSet =
                    statement.executeQuery();

            System.out.println("\n");
            System.out.println(
                    "=================================================="
            );

            System.out.println(
                    "              EMPLOYEE ATTENDANCE"
            );

            System.out.println(
                    "=================================================="
            );

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println(
                        "Attendance ID : "
                        + resultSet.getInt("attendance_id")
                );

                System.out.println(
                        "Employee      : "
                        + resultSet.getString("name")
                );

                System.out.println(
                        "Date          : "
                        + resultSet.getString("attendance_date")
                );

                System.out.println(
                        "Status        : "
                        + resultSet.getString("status")
                );

                System.out.println(
                        "--------------------------------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No attendance records found."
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
    // 4. ATTENDANCE SUMMARY
    // =====================================================

    public void attendanceSummary(int employeeId) {

        String sql =
                "SELECT "
                + "COUNT(*) AS total_days, "
                + "SUM(CASE WHEN status = 'PRESENT' "
                + "THEN 1 ELSE 0 END) AS present_days, "
                + "SUM(CASE WHEN status = 'ABSENT' "
                + "THEN 1 ELSE 0 END) AS absent_days, "
                + "SUM(CASE WHEN status = 'LEAVE' "
                + "THEN 1 ELSE 0 END) AS leave_days "
                + "FROM attendance "
                + "WHERE employee_id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            ResultSet resultSet =
                    statement.executeQuery();

            if (resultSet.next()) {

                int total =
                        resultSet.getInt("total_days");

                int present =
                        resultSet.getInt("present_days");

                int absent =
                        resultSet.getInt("absent_days");

                int leave =
                        resultSet.getInt("leave_days");

                System.out.println("\n");
                System.out.println(
                        "=========================================="
                );

                System.out.println(
                        "          ATTENDANCE SUMMARY"
                );

                System.out.println(
                        "=========================================="
                );

                System.out.println(
                        "Total Records : " + total
                );

                System.out.println(
                        "Present       : " + present
                );

                System.out.println(
                        "Absent        : " + absent
                );

                System.out.println(
                        "Leave         : " + leave
                );

                if (total > 0) {

                    double percentage =
                            ((double) present / total) * 100;

                    System.out.printf(
                            "Attendance %%  : %.2f%%\n",
                            percentage
                    );
                }

                System.out.println(
                        "=========================================="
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
    // 5. CHECK EMPLOYEE EXISTS
    // =====================================================

    public boolean employeeExists(int employeeId) {

        String sql =
                "SELECT employee_id "
                + "FROM employees "
                + "WHERE employee_id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            ResultSet resultSet =
                    statement.executeQuery();

            boolean exists =
                    resultSet.next();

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