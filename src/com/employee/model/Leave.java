package com.employee.model;

public class Leave {

    private int leaveId;
    private int employeeId;
    private String leaveType;
    private String startDate;
    private String endDate;
    private String reason;
    private String status;


    // =====================================================
    // CONSTRUCTOR FOR NEW LEAVE
    // =====================================================

    public Leave(
            int employeeId,
            String leaveType,
            String startDate,
            String endDate,
            String reason) {

        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;

        // New leave applications are automatically PENDING
        this.status = "PENDING";
    }


    // =====================================================
    // FULL CONSTRUCTOR
    // =====================================================

    public Leave(
            int leaveId,
            int employeeId,
            String leaveType,
            String startDate,
            String endDate,
            String reason,
            String status) {

        this.leaveId = leaveId;
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = status;
    }


    // =====================================================
    // GETTERS
    // =====================================================

    public int getLeaveId() {
        return leaveId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }


    // =====================================================
    // SETTERS
    // =====================================================

    public void setLeaveId(int leaveId) {
        this.leaveId = leaveId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}