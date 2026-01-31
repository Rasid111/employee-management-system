package repositories;

import models.Employee;
import models.SortType;

import java.util.ArrayList;

public interface EmployeeRepository {
    public ArrayList<Employee> getEmployees();
    public Employee getEmployee(int id);
    public Employee getEmployee(String name);
    public boolean addEmployee(Employee employee);
    public boolean deleteEmployee(int id);
    public void sortEmployees(SortType type);
}

