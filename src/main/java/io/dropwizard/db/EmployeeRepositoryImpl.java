package io.dropwizard.db;

import io.dropwizard.api.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeRepositoryImpl implements EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();

    {
        employees.add(new Employee(1, "Lokesh", "Gupta", "test1@gmail.com"));
        employees.add(new Employee(2, "John", "Gruber", "test2@gmail.com"));
        employees.add(new Employee(3, "Melcum", "Marshal", "test3@gmail.com"));
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    @Override
    public Optional<Employee> findById(int id) {
        return employees.stream().filter(e -> e.getId() == id).findFirst();
    }

    @Override
    public Employee save(Employee employee) {
        employees.add(employee);
        return employee;
    }

    @Override
    public void update(int id, Employee employee) {
        Optional<Employee> existingEmployee = findById(id);
        if (existingEmployee.isPresent()) {
            employees.remove(existingEmployee.get());
            employees.add(employee);
        }
    }

    @Override
    public void deleteById(int id) {
        employees.removeIf(e -> e.getId() == id);
    }
}
