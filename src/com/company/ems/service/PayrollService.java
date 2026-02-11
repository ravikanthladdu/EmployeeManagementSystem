package com.company.ems.service;

import static java.lang.Math.round;

public class PayrollService {

    /*public double calculateSalary(double baseSalary, int attendanceDays,double allowances,
                                  double deductions) {
        double perDaySalary = baseSalary / 30;
        return perDaySalary * attendanceDays;
    }*/
    public double calculateSalary(double baseSalary,
                                  int attendanceDays,
                                  double allowances,
                                  double deductions) {

        double earnedSalary = calculateEarnedSalary(baseSalary, attendanceDays);
        double afterAllowance = applyAllowances(earnedSalary, allowances);
        return applyDeductions(afterAllowance, deductions);
    }

    private double calculateEarnedSalary(double baseSalary, int attendanceDays) {
        double perDaySalary = baseSalary / 30;
        return perDaySalary * attendanceDays;
    }

    public double applyAllowances(double salary, double allowances) {
        return salary + allowances;
    }

    public double applyDeductions(double salary, double deductions) {
        return salary - deductions;
    }


    public void generatePayroll(double salary) {
        System.out.println("Generated Salary: " + round(salary));
    }

}

