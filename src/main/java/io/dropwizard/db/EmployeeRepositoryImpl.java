package io.dropwizard.db;

import io.dropwizard.api.Employee;

import java.util.List;
import java.util.Optional;

public class EmployeeRepositoryImpl implements EmployeeRepository {

    private final EmployeeDAO employeeDAO;

    public EmployeeRepositoryImpl(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Override
    public List<Employee> findAll() {
        return employeeDAO.findAll();
    }

    @Override
    public Optional<Employee> findById(int id) {
        return employeeDAO.findById(id);
    }

    @Override
    public Employee save(Employee employee) {
        int newId = employeeDAO.insert(employee);
        employee.setId(newId);
        return employee;
    }

    @Override
    public boolean update(Employee employee) {
        return employeeDAO.update(employee) > 0;
    }

    @Override
    public boolean deleteById(int id) {
        return employeeDAO.delete(id) > 0;
    }
}
