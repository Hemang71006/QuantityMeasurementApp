package com.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the custom unchecked exception used by measurement operations.
 */
class QuantityMeasurementExceptionTest {

    // A message-only exception must expose the supplied message.
    @Test
    void givenMessage_whenConstructed_shouldExposeMessage() {

        QuantityMeasurementException exception =
                new QuantityMeasurementException("Invalid measurement");

        assertEquals("Invalid measurement", exception.getMessage());
    }

    // A message-only exception has no cause.
    @Test
    void givenMessage_whenConstructed_shouldHaveNoCause() {

        QuantityMeasurementException exception =
                new QuantityMeasurementException("Invalid measurement");

        assertNull(exception.getCause());
    }

    // The message and cause constructor must preserve both values.
    @Test
    void givenMessageAndCause_whenConstructed_shouldExposeBoth() {

        IllegalArgumentException cause =
                new IllegalArgumentException("root cause");

        QuantityMeasurementException exception =
                new QuantityMeasurementException("Wrapper message", cause);

        assertEquals("Wrapper message", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    // The exception must remain unchecked.
    @Test
    void givenException_whenChecked_shouldBeRuntimeException() {

        QuantityMeasurementException exception =
                new QuantityMeasurementException("failure");

        assertInstanceOf(RuntimeException.class, exception);
    }

    // The exception must be serializable with a stable identifier.
    @Test
    void givenException_whenSerializableContractChecked_shouldBeSerializable() {

        QuantityMeasurementException exception =
                new QuantityMeasurementException("failure");

        assertNotNull(exception);
        assertInstanceOf(java.io.Serializable.class, exception);
    }
}
