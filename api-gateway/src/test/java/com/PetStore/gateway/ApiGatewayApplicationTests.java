package com.PetStore.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Context-load smoke test (added with the Spring Boot 4.2 upgrade):
 * verifies gateway routes, security and springdoc aggregation wiring
 * start on the new platform. JWT issuer discovery is lazy, so no
 * Keycloak instance is needed.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiGatewayApplicationTests {

    @Test
    void contextLoads() {
    }
}
