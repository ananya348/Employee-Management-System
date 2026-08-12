package com.employee;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import com.employee.dao.AttendanceDAO;
import com.employee.dao.DepartmentDAO;
import com.employee.dao.EmployeeDAO;
import com.employee.dao.LeaveDAO;

import com.employee.model.Attendance;
import com.employee.model.Employee;
import com.employee.model.Leave;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static EmployeeDAO employeeDAO = new EmployeeDAO();
    static DepartmentDAO departmentDAO = new DepartmentDAO();
    static LeaveDAO leaveDAO = new LeaveDAO();
    static AttendanceDAO attendanceDAO = new AttendanceDAO();


    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        int choice;

        do {

            showMenu();

            choice = readInt("Enter your choice: ");

            switch (choice) {

                // ================= EMPLOYEE =================

                case 1:
                    addEmployee();
                    break;

                case 2:
                    employeeDAO.viewAllEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
                    break;


                // ================= LEAVE =================

                case 6:
                    applyLeave();
                    break;

                case 7:
                    viewAllLeaves();
                    break;

                case 8:
                    viewEmployeeLeaves();
                    break;

                case 9:
                    approveLeave();
                    break;

                case 10:
                    rejectLeave();
                    break;

                case 11:
                    cancelLeave();
                    break;


                // ================= ATTENDANCE =================

                case 12:
                    markAttendance();
                    break;

                case 13:
                    attendanceDAO.viewAllAttendance();
                    break;

                case 14:
                    viewEmployeeAttendance();
                    break;

                case 15:
                    attendanceSummary();
                    break;


                // ================= EXIT =================

                case 16:

                    System.out.println();
                    System.out.println(
                            "Thank you for using Employee Management System!"
                    );

                    break;


                default:

                    System.out.println(
                            "\nInvalid choice. Please enter a number between 1 and 16."
                    );
            }

        } while (choice != 16);

        scanner.close();
    }


    // =====================================================
    // MENU
    // =====================================================

    public static void showMenu() {

        System.out.println();
        System.out.println(
                "=================================================="
        );

        System.out.println(
                "          EMPLOYEE MANAGEMENT SYSTEM"
        );

        System.out.println(
                "=================================================="
        );


        System.out.println();
        System.out.println("--- EMPLOYEE MANAGEMENT ---");

        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");


        System.out.println();
        System.out.println("--- LEAVE MANAGEMENT ---");

        System.out.println("6. Apply for Leave");
        System.out.println("7. View All Leaves");
        System.out.println("8. View Employee Leaves");
        System.out.println("9. Approve Leave");
        System.out.println("10. Reject Leave");
        System.out.println("11. Cancel Leave");


        System.out.println();
        System.out.println("--- ATTENDANCE MANAGEMENT ---");

        System.out.println("12. Mark Attendance");
        System.out.println("13. View All Attendance");
        System.out.println("14. View Employee Attendance");
        System.out.println("15. Attendance Summary");


        System.out.println();
        System.out.println("16. Exit");

        System.out.println(
                "=================================================="
        );
    }


    // =====================================================
    // 1. ADD EMPLOYEE
    // =====================================================

    public static void addEmployee() {

        System.out.println(
                "\n---------- ADD EMPLOYEE ----------"
        );


        String name =
                readNonEmptyString("Enter name: ");


        String email =
                readEmail();


        String phone =
                readPhone();


        System.out.println("\nAvailable Departments:");

        departmentDAO.viewDepartments();


        int departmentId;

        while (true) {

            departmentId =
                    readPositiveInt(
                            "Enter department ID: "
                    );

            if (departmentDAO.departmentExists(
                    departmentId)) {

                break;
            }

            System.out.println(
                    "Invalid department ID. Please try again."
            );
        }


        String joiningDate =
                readDate(
                        "Enter joining date (YYYY-MM-DD): "
                );


        double salary;

        while (true) {

            salary =
                    readDouble("Enter salary: ");

            if (salary > 0) {

                break;
            }

            System.out.println(
                    "Salary must be greater than 0."
            );
        }


        Employee employee =
                new Employee(
                        name,
                        email,
                        phone,
                        departmentId,
                        joiningDate,
                        salary
                );


        boolean added =
                employeeDAO.addEmployee(employee);


        if (added) {

            System.out.println(
                    "\n✓ Employee added successfully!"
            );

        } else {

            System.out.println(
                    "\n✗ Failed to add employee."
            );
        }
    }


    // =====================================================
    // 3. SEARCH EMPLOYEE
    // =====================================================

    public static void searchEmployee() {

        System.out.println(
                "\n---------- SEARCH EMPLOYEE ----------"
        );


        int employeeId =
                readPositiveInt(
                        "Enter employee ID: "
                );


        employeeDAO.searchEmployee(employeeId);
    }


    // =====================================================
    // 4. UPDATE EMPLOYEE
    // =====================================================

    public static void updateEmployee() {

        System.out.println(
                "\n---------- UPDATE EMPLOYEE ----------"
        );


        int employeeId =
                readPositiveInt(
                        "Enter employee ID: "
                );


        String name =
                readNonEmptyString(
                        "Enter new name: "
                );


        String email =
                readEmail();


        String phone =
                readPhone();


        System.out.println("\nAvailable Departments:");

        departmentDAO.viewDepartments();


        int departmentId;

        while (true) {

            departmentId =
                    readPositiveInt(
                            "Enter new department ID: "
                    );

            if (departmentDAO.departmentExists(
                    departmentId)) {

                break;
            }

            System.out.println(
                    "Invalid department ID."
            );
        }


        String joiningDate =
                readDate(
                        "Enter joining date (YYYY-MM-DD): "
                );


        double salary;

        while (true) {

            salary =
                    readDouble(
                            "Enter new salary: "
                    );

            if (salary > 0) {

                break;
            }

            System.out.println(
                    "Salary must be greater than 0."
            );
        }


        boolean updated =
                employeeDAO.updateEmployee(
                        employeeId,
                        name,
                        email,
                        phone,
                        departmentId,
                        joiningDate,
                        salary
                );


        if (updated) {

            System.out.println(
                    "\n✓ Employee updated successfully!"
            );

        } else {

            System.out.println(
                    "\n✗ Employee not found."
            );
        }
    }


    // =====================================================
    // 5. DELETE EMPLOYEE
    // =====================================================

    public static void deleteEmployee() {

        System.out.println(
                "\n---------- DELETE EMPLOYEE ----------"
        );


        int employeeId =
                readPositiveInt(
                        "Enter employee ID: "
                );


        System.out.print(
                "Are you sure you want to delete "
                + "this employee? (yes/no): "
        );


        String confirmation =
                scanner.nextLine();


        if (confirmation.equalsIgnoreCase("yes")) {

            boolean deleted =
                    employeeDAO.deleteEmployee(
                            employeeId
                    );


            if (deleted) {

                System.out.println(
                        "\n✓ Employee deleted successfully!"
                );

            } else {

                System.out.println(
                        "\n✗ Employee not found."
                );
            }

        } else {

            System.out.println(
                    "\nDelete operation cancelled."
            );
        }
    }


    // =====================================================
    // 6. APPLY FOR LEAVE
    // =====================================================

    public static void applyLeave() {

        System.out.println(
                "\n---------- APPLY FOR LEAVE ----------"
        );


        int employeeId;

        while (true) {

            employeeId =
                    readPositiveInt(
                            "Enter employee ID: "
                    );


            if (leaveDAO.employeeExists(
                    employeeId)) {

                break;
            }


            System.out.println(
                    "Employee does not exist. "
                    + "Please enter a valid employee ID."
            );
        }


        System.out.println("\nLeave Types:");

        System.out.println("1. Casual");
        System.out.println("2. Sick");
        System.out.println("3. Emergency");
        System.out.println("4. Other");


        int typeChoice =
                readInt(
                        "Select leave type: "
                );


        String leaveType;


        switch (typeChoice) {

            case 1:

                leaveType = "Casual";
                break;

            case 2:

                leaveType = "Sick";
                break;

            case 3:

                leaveType = "Emergency";
                break;

            case 4:

                leaveType = "Other";
                break;

            default:

                System.out.println(
                        "Invalid leave type."
                );

                return;
        }


        String startDate =
                readDate(
                        "Enter start date (YYYY-MM-DD): "
                );


        String endDate =
                readDate(
                        "Enter end date (YYYY-MM-DD): "
                );


        if (LocalDate.parse(endDate)
                .isBefore(
                        LocalDate.parse(startDate)
                )) {

            System.out.println(
                    "End date cannot be before start date."
            );

            return;
        }


        String reason =
                readNonEmptyString(
                        "Enter reason: "
                );


        Leave leave =
                new Leave(
                        employeeId,
                        leaveType,
                        startDate,
                        endDate,
                        reason
                );


        boolean applied =
                leaveDAO.applyLeave(leave);


        if (applied) {

            System.out.println(
                    "\n✓ Leave application submitted!"
            );

            System.out.println(
                    "Status: PENDING"
            );

        } else {

            System.out.println(
                    "\n✗ Failed to apply for leave."
            );
        }
    }


    // =====================================================
    // 7. VIEW ALL LEAVES
    // =====================================================

    public static void viewAllLeaves() {

        System.out.println(
                "\n---------- ALL LEAVE RECORDS ----------"
        );


        leaveDAO.viewAllLeaves();
    }


    // =====================================================
    // 8. VIEW EMPLOYEE LEAVES
    // =====================================================

    public static void viewEmployeeLeaves() {

        System.out.println(
                "\n---------- EMPLOYEE LEAVES ----------"
        );


        int employeeId =
                readPositiveInt(
                        "Enter employee ID: "
                );


        if (!leaveDAO.employeeExists(
                employeeId)) {

            System.out.println(
                    "Employee does not exist."
            );

            return;
        }


        leaveDAO.viewEmployeeLeaves(
                employeeId
        );
    }


    // =====================================================
    // 9. APPROVE LEAVE
    // =====================================================

    public static void approveLeave() {

        System.out.println(
                "\n---------- APPROVE LEAVE ----------"
        );


        int leaveId =
                readPositiveInt(
                        "Enter leave ID: "
                );


        boolean approved =
                leaveDAO.approveLeave(
                        leaveId
                );


        if (approved) {

            System.out.println(
                    "\n✓ Leave approved successfully!"
            );

        } else {

            System.out.println(
                    "\n✗ Leave not found."
            );
        }
    }


    // =====================================================
    // 10. REJECT LEAVE
    // =====================================================

    public static void rejectLeave() {

        System.out.println(
                "\n---------- REJECT LEAVE ----------"
        );


        int leaveId =
                readPositiveInt(
                        "Enter leave ID: "
                );


        boolean rejected =
                leaveDAO.rejectLeave(
                        leaveId
                );


        if (rejected) {

            System.out.println(
                    "\n✓ Leave rejected successfully!"
            );

        } else {

            System.out.println(
                    "\n✗ Leave not found."
            );
        }
    }


    // =====================================================
    // 11. CANCEL LEAVE
    // =====================================================

    public static void cancelLeave() {

        System.out.println(
                "\n---------- CANCEL LEAVE ----------"
        );


        int leaveId =
                readPositiveInt(
                        "Enter leave ID: "
                );


        boolean cancelled =
                leaveDAO.cancelLeave(
                        leaveId
                );


        if (cancelled) {

            System.out.println(
                    "\n✓ Leave cancelled successfully!"
            );

        } else {

            System.out.println(
                    "\n✗ Leave could not be cancelled."
            );

            System.out.println(
                    "Only PENDING leaves can be cancelled."
            );
        }
    }


    // =====================================================
    // 12. MARK ATTENDANCE
    // =====================================================

    public static void markAttendance() {

        System.out.println(
                "\n---------- MARK ATTENDANCE ----------"
        );


        int employeeId;


        while (true) {

            employeeId =
                    readPositiveInt(
                            "Enter employee ID: "
                    );


            if (attendanceDAO.employeeExists(
                    employeeId)) {

                break;
            }


            System.out.println(
                    "Employee does not exist."
            );
        }


        String date =
                readDate(
                        "Enter attendance date (YYYY-MM-DD): "
                );


        System.out.println(
                "\nAttendance Status:"
        );

        System.out.println(
                "1. PRESENT"
        );

        System.out.println(
                "2. ABSENT"
        );

        System.out.println(
                "3. LEAVE"
        );


        int statusChoice =
                readInt(
                        "Select status: "
                );


        String status;


        switch (statusChoice) {

            case 1:

                status = "PRESENT";
                break;

            case 2:

                status = "ABSENT";
                break;

            case 3:

                status = "LEAVE";
                break;

            default:

                System.out.println(
                        "Invalid attendance status."
                );

                return;
        }


        Attendance attendance =
                new Attendance(
                        employeeId,
                        date,
                        status
                );


        boolean marked =
                attendanceDAO.markAttendance(
                        attendance
                );


        if (marked) {

            System.out.println(
                    "\n✓ Attendance marked successfully!"
            );

        } else {

            System.out.println(
                    "\n✗ Attendance could not be marked."
            );

            System.out.println(
                    "Attendance may already exist "
                    + "for this employee and date."
            );
        }
    }


    // =====================================================
    // 14. VIEW EMPLOYEE ATTENDANCE
    // =====================================================

    public static void viewEmployeeAttendance() {

        System.out.println(
                "\n---------- EMPLOYEE ATTENDANCE ----------"
        );


        int employeeId =
                readPositiveInt(
                        "Enter employee ID: "
                );


        if (!attendanceDAO.employeeExists(
                employeeId)) {

            System.out.println(
                    "Employee does not exist."
            );

            return;
        }


        attendanceDAO.viewEmployeeAttendance(
                employeeId
        );
    }


    // =====================================================
    // 15. ATTENDANCE SUMMARY
    // =====================================================

    public static void attendanceSummary() {

        System.out.println(
                "\n---------- ATTENDANCE SUMMARY ----------"
        );


        int employeeId =
                readPositiveInt(
                        "Enter employee ID: "
                );


        if (!attendanceDAO.employeeExists(
                employeeId)) {

            System.out.println(
                    "Employee does not exist."
            );

            return;
        }


        attendanceDAO.attendanceSummary(
                employeeId
        );
    }


    // =====================================================
    // INPUT VALIDATION
    // =====================================================

    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input =
                    scanner.nextLine();


            try {

                return Integer.parseInt(
                        input
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }


    // =====================================================
    // POSITIVE INTEGER
    // =====================================================

    public static int readPositiveInt(
            String message) {

        while (true) {

            int value =
                    readInt(message);


            if (value > 0) {

                return value;
            }


            System.out.println(
                    "Value must be greater than 0."
            );
        }
    }


    // =====================================================
    // DOUBLE INPUT
    // =====================================================

    public static double readDouble(
            String message) {

        while (true) {

            System.out.print(message);

            String input =
                    scanner.nextLine();


            try {

                return Double.parseDouble(
                        input
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid amount."
                );
            }
        }
    }


    // =====================================================
    // NON-EMPTY STRING
    // =====================================================

    public static String readNonEmptyString(
            String message) {

        while (true) {

            System.out.print(message);

            String input =
                    scanner.nextLine().trim();


            if (!input.isEmpty()) {

                return input;
            }


            System.out.println(
                    "This field cannot be empty."
            );
        }
    }


    // =====================================================
    // EMAIL VALIDATION
    // =====================================================

    public static String readEmail() {

        while (true) {

            System.out.print(
                    "Enter email: "
            );


            String email =
                    scanner.nextLine().trim();


            if (email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
            )) {

                return email;
            }


            System.out.println(
                    "Please enter a valid email address."
            );
        }
    }


    // =====================================================
    // PHONE VALIDATION
    // =====================================================

    public static String readPhone() {

        while (true) {

            System.out.print(
                    "Enter phone: "
            );


            String phone =
                    scanner.nextLine().trim();


            if (phone.matches(
                    "\\d{10}"
            )) {

                return phone;
            }


            System.out.println(
                    "Phone number must contain exactly 10 digits."
            );
        }
    }


    // =====================================================
    // DATE VALIDATION
    // =====================================================

    public static String readDate(
            String message) {

        while (true) {

            System.out.print(message);

            String date =
                    scanner.nextLine().trim();


            if (!date.matches(
                    "\\d{4}-\\d{2}-\\d{2}"
            )) {

                System.out.println(
                        "Please use YYYY-MM-DD format."
                );

                continue;
            }


            try {

                LocalDate.parse(date);

                return date;

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date. Please try again."
                );
            }
        }
    }
}