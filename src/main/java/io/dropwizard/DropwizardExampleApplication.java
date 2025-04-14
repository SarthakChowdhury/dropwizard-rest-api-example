package io.dropwizard;

import io.dropwizard.core.Application;
import io.dropwizard.core.EmployeeService;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import io.dropwizard.db.EmployeeDAO;
import io.dropwizard.db.EmployeeRepositoryImpl;
import io.dropwizard.health.TemplateHealthCheck;
import io.dropwizard.jdbi3.JdbiFactory;
import io.dropwizard.resources.EmployeeResource;
import io.dropwizard.resources.HelloWorldResource;
import org.jdbi.v3.core.Jdbi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DropwizardExampleApplication extends Application<DropwizardExampleConfiguration> {

    private static final Logger LOGGER = LoggerFactory.getLogger(DropwizardExampleApplication.class);

    public static void main(final String[] args) throws Exception {
        new DropwizardExampleApplication().run(args);
    }

    @Override
    public String getName() {
        return "DropwizardExample";
    }

    @Override
    public void initialize(final Bootstrap<DropwizardExampleConfiguration> bootstrap) {
        // TODO: application initialization
    }

    @Override
    public void run(final DropwizardExampleConfiguration configuration,
                    final Environment environment) {
        final JdbiFactory factory = new JdbiFactory();
        final Jdbi jdbi = factory.build(environment, configuration.getDataSourceFactory(), "mysql");
        final EmployeeDAO employeeDAO = jdbi.onDemand(EmployeeDAO.class);
        final EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl(employeeDAO);

        LOGGER.info("Registering REST resources");
        environment.jersey().register(new HelloWorldResource(configuration.getTemplate(), configuration.getDefaultName()));
        environment.jersey().register(new EmployeeResource(environment.getValidator(), new EmployeeService(employeeRepository)));

        TemplateHealthCheck healthCheck = new TemplateHealthCheck(configuration.getTemplate());
        environment.healthChecks().register("template", healthCheck);
    }
}
