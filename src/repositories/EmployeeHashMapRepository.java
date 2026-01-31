package repositories;

import comparators.EmployeeDepartmentThenNameComparator;
import comparators.EmployeeNameComparator;
import comparators.EmployeeSalaryComparator;
import models.Employee;
import models.SortType;

import java.util.ArrayList;
import java.util.HashMap;

public class EmployeeHashMapRepository implements EmployeeRepository {
    private final HashMap<Integer, Employee> Employees = new HashMap<>();

    @Override
    public ArrayList<Employee> getEmployees() {
        return new ArrayList<>(Employees.values());
    }

    @Override
    public Employee getEmployee(int id) {
        return Employees.get(id);
    }

    @Override
    public Employee getEmployee(String name) {
        return Employees
                .values()
                .stream()
                .filter(e -> e.getName().contains(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean addEmployee(Employee employee) {
        return Employees.putIfAbsent(employee.getId(), employee) == null;
    }

    @Override
    public boolean deleteEmployee(int id) {
        Employees.remove(id);
        return true;
    }
    @Override

    public void sortEmployees(SortType type) {
        throw new UnsupportedOperationException();
    }
}
