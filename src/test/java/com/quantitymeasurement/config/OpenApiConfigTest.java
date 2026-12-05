package com.quantitymeasurement.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Configuration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC17 - Spring Boot Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Verifies the OpenAPI metadata configuration exposed by the application.
 */
class OpenApiConfigTest {

    // The configuration class must be registered with Spring.
    @Test
    void givenOpenApiConfig_whenClassInspected_shouldBeConfiguration() {

        assertTrue(
                OpenApiConfig.class.isAnnotationPresent(Configuration.class)
        );
    }

    // The class must declare the OpenAPI definition consumed by springdoc.
    @Test
    void givenOpenApiConfig_whenClassInspected_shouldDeclareOpenApiDefinition() {

        assertTrue(
                OpenApiConfig.class.isAnnotationPresent(
                        OpenAPIDefinition.class
                )
        );
    }

    // The documented title must identify the quantity measurement API.
    @Test
    void givenOpenApiDefinition_whenTitleRead_shouldMatchApplicationTitle() {

        assertEquals(
                "Quantity Measurement API",
                readInfo().title()
        );
    }

    // The documented version must remain stable for API consumers.
    @Test
    void givenOpenApiDefinition_whenVersionRead_shouldReturnOne() {

        assertEquals("1.0", readInfo().version());
    }

    // The description must describe the REST capabilities of the API.
    @Test
    void givenOpenApiDefinition_whenDescriptionRead_shouldDescribeRestApi() {

        assertTrue(readInfo().description().contains("REST API"));
    }

    // The configuration class must be instantiable by the container.
    @Test
    void givenOpenApiConfig_whenInstantiated_shouldNotBeNull() {

        assertNotNull(new OpenApiConfig());
    }

    // Helper that extracts the configured OpenAPI information.
    private Info readInfo() {
        return OpenApiConfig.class
                .getAnnotation(OpenAPIDefinition.class)
                .info();
    }
}
