package com.company.ems.service;

public class PayrollService {

    public double calculateSalary(double baseSalary, int attendanceDays) {
        double perDaySalary = baseSalary / 30;
        return perDaySalary * attendanceDays;
    }

    public void generatePayroll(double salary) {
        System.out.println("Generated Salary: " + salary);
    }
}
