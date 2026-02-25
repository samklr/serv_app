package com.servantin.api;

import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.DockerClientFactory;

public class TestContainerHolder {
    public static final PostgreSQLContainer<?> postgres;
    public static final boolean dockerAvailable;

    static {
        boolean available = false;
        PostgreSQLContainer<?> container = null;
        try {
            if (DockerClientFactory.instance().isDockerAvailable()) {
                container = new PostgreSQLContainer<>("postgres:15-alpine");
                container.start();
                available = true;
            }
        } catch (Throwable e) {
            // Docker not available or other issue starting container
        }
        postgres = container;
        dockerAvailable = available;
    }
}
