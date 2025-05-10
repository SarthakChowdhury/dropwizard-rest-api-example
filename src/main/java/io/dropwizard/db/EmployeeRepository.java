package io.dropwizard.db;

import io.dropwizard.api.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    List<Employee> findAll();

    Optional<Employee> findById(int id);

    Employee save(Employee employee);

    boolean update(Employee employee);

    boolean deleteById(int id);
}