package org.example;

import org.example.Service.EmployeeService;


public class Main {
    public static void main(String[] args) {

        EmployeeService.getAllEmployees();
        EmployeeService.getEmployeeById(102);
        EmployeeService.addEmployee(
                110, "Test User", "test@gmail.com", 2, 70000);
        EmployeeService.updateSalary(110, 80000);
        EmployeeService.deleteEmployee(110);
    }
}
