
package com.company.ems.service;

import com.company.ems.model.Employee;
import com.company.ems.repository.EmployeeRepository;

public class EmployeeService {

    private EmployeeRepository repository = new EmployeeRepository();

    public void addEmployee(int id, String name, String dept, double salary) {
        Employee employee = new Employee(id, name, dept, salary);
        repository.addEmployee(employee);
        System.out.println("Employee added successfully");
    }

    public void viewEmployees() {
        if (repository.getAllEmployees().isEmpty()) {
            System.out.println("No employees found");
            return;
        }

        for (Employee e : repository.getAllEmployees()) {
            System.out.println(
                    e.getId() + " | " +
                            e.getName() + " | " +
                            e.getDepartment() + " | " +
                            e.getSalary()
            );
        }
    }

    public void updateEmployeeSalary(int id, double newSalary) {
        Employee employee = repository.getEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee not found");
            return;
        }

        employee.setSalary(newSalary);
        System.out.println("Salary updated successfully");
    }

    public void deleteEmployee(int id) {
        Employee employee = repository.getEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee not found");
            return;
        }

        repository.deleteEmployee(employee);
        System.out.println("Employee deleted successfully");
    }
}

