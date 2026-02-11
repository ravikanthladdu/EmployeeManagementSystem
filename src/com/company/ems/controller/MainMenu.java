
package com.company.ems.controller;

import com.company.ems.service.*;

import java.util.Scanner;

public class MainMenu {

    private EmployeeService employeeService = new EmployeeService();
    private AttendanceService attendanceService = new AttendanceService();
    private PayrollService payrollService = new PayrollService();
    private Scanner sc = new Scanner(System.in);

    public void showMenu() {

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Mark Attendance");
            System.out.println("6. Calculate Payroll");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    employeeService.addEmployee(id, name, dept, salary);
                    break;

                case 2:
                    employeeService.viewEmployees();
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    int uid = sc.nextInt();
                    System.out.print("New Salary: ");
                    double newSalary = sc.nextDouble();
                    employeeService.updateEmployeeSalary(uid, newSalary);
                    break;

                case 4:
                    System.out.print("Employee ID: ");
                    int did = sc.nextInt();
                    employeeService.deleteEmployee(did);
                    break;

                case 5:
                    System.out.print("Employee ID: ");
                    int aid = sc.nextInt();
                    attendanceService.markAttendance(aid);
                    break;

                case 6:
                    System.out.print("Base Salary: ");
                    double base = sc.nextDouble();
                    System.out.print("Attendance Days: ");
                    int days = sc.nextInt();

                    System.out.print("Allowances: ");
                    double allowances=sc.nextDouble();

                    System.out.print("Deductions: ");
                    double deductions = sc.nextDouble();
                    double finalSalary = payrollService.calculateSalary(base, days, allowances, deductions);
                    payrollService.generatePayroll(finalSalary);
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}
