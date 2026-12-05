package com.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Project Name : Quantity Measurement App
 * Module : UC16 - Database Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the database exception used to wrap JDBC failures.
 */
class DatabaseExceptionTest {

    // A message-only database exception must expose the message.
    @Test
    void givenMessage_whenConstructed_shouldExposeMessage() {

        DatabaseException exception = new DatabaseException("Database failure");

        assertEquals("Database failure", exception.getMessage());
    }

    // A message-only database exception has no cause.
    @Test
    void givenMessage_whenConstructed_shouldHaveNoCause() {

        DatabaseException exception = new DatabaseException("Database failure");

        assertNull(exception.getCause());
    }

    // The message and cause constructor must preserve both values.
    @Test
    void givenMessageAndCause_whenConstructed_shouldExposeBoth() {

        RuntimeException cause = new RuntimeException("root cause");

        DatabaseException exception =
                new DatabaseException("Wrapper message", cause);

        assertEquals("Wrapper message", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    // Database failures must remain unchecked.
    @Test
    void givenException_whenChecked_shouldBeRuntimeException() {

        DatabaseException exception = new DatabaseException("failure");

        assertInstanceOf(RuntimeException.class, exception);
    }

    // The exception must be serializable for framework compatibility.
    @Test
    void givenException_whenSerializableContractChecked_shouldBeSerializable() {

        DatabaseException exception = new DatabaseException("failure");

        assertNotNull(exception);
        assertInstanceOf(java.io.Serializable.class, exception);
    }
}
