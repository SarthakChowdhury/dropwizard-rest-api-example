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

    public boolean updateEmployee(Employee employee) {
        return repository.update(employee);
    }

    public boolean deleteEmployee(int id) {
        return repository.deleteById(id);
    }
}
