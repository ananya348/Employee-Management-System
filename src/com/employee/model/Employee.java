package com.employee.model;

public class Employee {

    private int employeeId;
    private String name;
    private String email;
    private String phone;
    private int departmentId;
    private String departmentName;
    private String joiningDate;
    private double salary;

    // Constructor for adding employee
    public Employee(String name, String email, String phone,
                    int departmentId, String joiningDate, double salary) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.departmentId = departmentId;
        this.joiningDate = joiningDate;
        this.salary = salary;
    }

    // Empty constructor
    public Employee() {
    }

    // Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public double getSalary() {
        return salary;
    }

    // Setters

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}