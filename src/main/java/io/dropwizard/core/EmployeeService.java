package io.dropwizard.core;

import io.dropwizard.api.Employee;
import io.dropwizard.db.EmployeeRepositoryImpl;

import java.util.List;
import java.util.Optional;

public class EmployeeService {

    private final EmployeeRepositoryImpl repository;

    public EmployeeService(EmployeeRepositoryImpl repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Optional<Employee> getEmployeeById(int id) {
        return repository.findById(id);
    }

    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    public void updateEmployee(int id, Employee employee) {
        repository.update(id, employee);
    }

    public void deleteEmployee(int id) {
        repository.deleteById(id);
    }
}
