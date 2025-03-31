package io.dropwizard.db;

import io.dropwizard.api.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    List<Employee> findAll();

    Optional<Employee> findById(int id);

    Employee save(Employee employee);

    void update(int id, Employee employee);

    void deleteById(int id);
}