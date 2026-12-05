package com.quantitymeasurement.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Project Name : Quantity Measurement App
 * Module : UC16 - Database Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests loading and typed access of application configuration properties.
 */
class ApplicationConfigTest {

    // Required string properties must be loaded from the test classpath.
    @Test
    void givenDatabaseDriverProperty_whenRequested_shouldReturnConfiguredValue() {

        assertEquals(
                "org.h2.Driver",
                ApplicationConfig.getProperty("db.driver")
        );
    }

    // A default value must be ignored when the property exists.
    @Test
    void givenExistingProperty_whenDefaultSupplied_shouldReturnConfiguredValue() {

        assertEquals(
                "database",
                ApplicationConfig.getProperty("app.repository.type", "cache")
        );
    }

    // A missing required property must fail fast.
    @Test
    void givenMissingProperty_whenRequested_shouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ApplicationConfig.getProperty("missing.property")
        );
    }

    // A missing optional property must fall back to the supplied default.
    @Test
    void givenMissingProperty_whenDefaultSupplied_shouldReturnDefault() {

        assertEquals(
                "fallback",
                ApplicationConfig.getProperty("missing.property", "fallback")
        );
    }

    // Integer properties must be parsed from configuration text.
    @Test
    void givenIntegerProperty_whenRequested_shouldReturnParsedValue() {

        assertEquals(
                5,
                ApplicationConfig.getIntProperty("db.pool.maximum-pool-size")
        );
    }

    // Long properties must be parsed from configuration text.
    @Test
    void givenLongProperty_whenRequested_shouldReturnParsedValue() {

        assertEquals(
                30000L,
                ApplicationConfig.getLongProperty("db.pool.connection-timeout")
        );
    }
}
