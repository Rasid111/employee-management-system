package services;

import comparators.EmployeeSalaryComparator;
import models.Employee;
import models.SortType;
import repositories.EmployeeRepository;

import java.awt.*;
import java.util.List;

public class EmployeeService {
    EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void printEmployee(int id) {
        System.out.println(employeeRepository.getEmployee(id));
    }
    public void printEmployee(String name) {
        System.out.println(employeeRepository.getEmployee(name));
    }
    public void printEmployees() {
        System.out.println(employeeRepository.getEmployees());
    }
    public void addEmployee(int id, String name, String department, double salary) {
        if (employeeRepository.addEmployee((new Employee(id, name, department, salary)))) {
            System.out.println("Employee added successfully!");
            return;
        }
        System.out.println("Employee already exists!");
    }
    public void deleteEmployee(int id) {
        if (employeeRepository.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully!");
        }
    }
    public void sortEmployees(SortType type) {
        employeeRepository.sortEmployees(type);
        System.out.println("Employee sorted successfully!");
    }
    public void salaryAnalytics() {
        double averageSalary = employeeRepository
                .getEmployees()
                .stream()
                .mapToDouble(e -> e.getSalary())
                .average()
                .orElse(0.0);
        double highestSalary = employeeRepository
                .getEmployees()
                .stream()
                .mapToDouble(e -> e.getSalary())
                .max()
                .orElse(0.0);
        List<Employee> top3Salaries = employeeRepository
                .getEmployees()
                .stream()
                .sorted(new EmployeeSalaryComparator())
                .limit(3)
                .toList();
        System.out.println("Average salary: " + averageSalary);
        System.out.println("Highest salary: " + highestSalary);
        System.out.println("Top 3 salaries: " + top3Salaries);
    }
}
