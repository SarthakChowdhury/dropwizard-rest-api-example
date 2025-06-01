package io.dropwizard.health;

import com.codahale.metrics.health.HealthCheck;
import io.dropwizard.core.EmployeeService;

public class EmployeeHealthCheck extends HealthCheck {

    private final EmployeeService employeeService;

    public EmployeeHealthCheck(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    protected Result check() throws Exception {
        try {
            employeeService.getAllEmployees();
            return Result.healthy();
        } catch (Exception e) {
            return Result.unhealthy("Cannot access EmployeeService: " + e.getMessage());
        }
    }
}
