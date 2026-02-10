
package com.company.ems.repository;

import com.company.ems.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private List<Employee> employeeList = new ArrayList<>();

        // CREATE
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }
      // READ - ALL
    public List<Employee> getAllEmployees() {
        return employeeList;
    }

        // READ - BY ID
    public Employee getEmployeeById(int id) {
        for (Employee e : employeeList) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

       // DELETE
    public void deleteEmployee(Employee employee) {
        employeeList.remove(employee);
    }
}
