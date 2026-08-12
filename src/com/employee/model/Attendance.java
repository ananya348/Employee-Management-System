package com.employee.model;

public class Attendance {

    private int attendanceId;
    private int employeeId;
    private String attendanceDate;
    private String status;


    // Constructor for new attendance
    public Attendance(
            int employeeId,
            String attendanceDate,
            String status) {

        this.employeeId = employeeId;
        this.attendanceDate = attendanceDate;
        this.status = status;
    }


    // Full constructor
    public Attendance(
            int attendanceId,
            int employeeId,
            String attendanceDate,
            String status) {

        this.attendanceId = attendanceId;
        this.employeeId = employeeId;
        this.attendanceDate = attendanceDate;
        this.status = status;
    }


    // Getters

    public int getAttendanceId() {
        return attendanceId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getAttendanceDate() {
        return attendanceDate;
    }

    public String getStatus() {
        return status;
    }


    // Setters

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setAttendanceDate(String attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}