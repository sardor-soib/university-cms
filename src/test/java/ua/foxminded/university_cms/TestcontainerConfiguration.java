package ua.foxminded.university_cms;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;

@TestConfiguration
public class TestcontainerConfiguration {

    /**
     * Provides a PostgreSQL Testcontainer for integration tests.
     * The container lifecycle is managed by Spring Boot when using @ServiceConnection.
     *
     * @return configured PostgreSQLContainer instance
     */

    @Bean
    @ServiceConnection
    public PostgreSQLContainer<?> postgreSQLContainer() {
        // Pin to a specific version for reproducibility
        return new PostgreSQLContainer<>("postgres:15-alpine")
                .withDatabaseName("testdb")
                .withUsername("test")
                .withPassword("test");
    }
}
