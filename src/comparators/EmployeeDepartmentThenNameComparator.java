package comparators;

import models.Employee;

import java.util.Comparator;

public class EmployeeDepartmentThenNameComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        int departmentCompare = e1.getDepartment().compareTo(e2.getDepartment());
        return departmentCompare != 0 ? departmentCompare : e1.getName().compareTo(e2.getName());
    }
}
