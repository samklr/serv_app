package com.servantin.api;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public abstract class BaseIntegrationTest {

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        if (TestContainerHolder.dockerAvailable && TestContainerHolder.postgres != null) {
            registry.add("spring.datasource.url", TestContainerHolder.postgres::getJdbcUrl);
            registry.add("spring.datasource.username", TestContainerHolder.postgres::getUsername);
            registry.add("spring.datasource.password", TestContainerHolder.postgres::getPassword);
            registry.add("spring.datasource.driver-class-name", () -> "org.postgresql.Driver");
        } else {
            // Fallback to H2 is handled by application-test.yml defaults
            // We just ensure we don't try to use PostgreSQL driver if Docker is missing
        }

        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
        registry.add("spring.flyway.enabled", () -> "false");
    }
}
