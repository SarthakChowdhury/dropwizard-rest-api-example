package io.dropwizard.db;

import io.dropwizard.api.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class EmployeeRepositoryImpl implements EmployeeRepository {

    private Logger logger = LoggerFactory.getLogger(EmployeeRepositoryImpl.class);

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
    public void update(Employee employee) {
        logger.info("Updating employee with {}", employee);
        employeeDAO.update(employee);
    }

    @Override
    public void deleteById(int id) {
        employeeDAO.delete(id);
    }
}
