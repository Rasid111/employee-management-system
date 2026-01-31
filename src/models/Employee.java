package models;

import exceptions.ValidationException;

import java.util.Objects;

public class Employee {
    private Integer id;
    private String name;
    private String department;
    private Double salary;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee employee)) return false;
        return Objects.equals(getId(), employee.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }

    public Employee() {}

    public Employee(Integer id, String name, String department, Double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws ValidationException {
        if (name.length() < 2)
            throw new ValidationException("Name length cannot be less than 2 characters.");
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) throws ValidationException {
        if (department.length() < 2)
            throw new ValidationException("Department name length cannot be less than 2 characters.");
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) throws ValidationException {
        if (salary <= 0)
            throw new ValidationException("Salary cannot be negative.");
        this.salary = salary;
    }
}