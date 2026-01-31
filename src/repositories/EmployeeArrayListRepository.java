package repositories;

import comparators.EmployeeDepartmentThenNameComparator;
import comparators.EmployeeNameComparator;
import comparators.EmployeeSalaryComparator;
import models.Employee;
import models.SortType;

import java.util.ArrayList;

public class EmployeeArrayListRepository implements EmployeeRepository {
    private final ArrayList<Employee> Employees = new ArrayList<Employee>();

    @Override
    public ArrayList<Employee> getEmployees() {
        return Employees;
    }

    @Override
    public Employee getEmployee(int id) {
        return Employees
                .stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Employee getEmployee(String name) {
        return Employees
                .stream()
                .filter(e -> e.getName().contains(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean addEmployee(Employee employee) {
        if(getEmployee(employee.getId()) == null) {
            return Employees.add(employee);
        }
        return false;
    }

    @Override
    public boolean deleteEmployee(int id) {
        return Employees.remove(getEmployee(id));
    }

    @Override
    public void sortEmployees(SortType type) {
        switch (type) {
            case BY_NAME:
                Employees.sort(new EmployeeNameComparator());
                break;
            case BY_SALARY:
                Employees.sort(new EmployeeSalaryComparator());
                break;
            case BY_DEPARTMENT_THEN_NAME:
                Employees.sort(new EmployeeDepartmentThenNameComparator());
                break;
        }
    }
}
