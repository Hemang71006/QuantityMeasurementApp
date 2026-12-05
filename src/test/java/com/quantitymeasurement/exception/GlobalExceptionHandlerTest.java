package com.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC17 - Spring Boot Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Verifies global exception handling maps exceptions to consistent
 * HTTP status codes and error response bodies.
 */
class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void givenQuantityMeasurementException_whenHandled_shouldReturnBadRequestWithMessage() {
        QuantityMeasurementException exception =
                new QuantityMeasurementException("Invalid measurement unit");

        ResponseEntity<Map<String, Object>> response =
                handler.handleQuantityException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.get("status"));
        assertEquals("Bad Request", body.get("error"));
        assertEquals("Invalid measurement unit", body.get("message"));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    void givenIllegalArgumentException_whenHandled_shouldReturnBadRequest() {
        IllegalArgumentException exception = new IllegalArgumentException("Bad argument");

        ResponseEntity<Map<String, Object>> response =
                handler.handleBadRequest(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Bad argument", response.getBody().get("message"));
    }

    @Test
    void givenArithmeticException_whenHandled_shouldReturnBadRequest() {
        ArithmeticException exception = new ArithmeticException("Divide by zero");

        ResponseEntity<Map<String, Object>> response =
                handler.handleBadRequest(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Divide by zero", response.getBody().get("message"));
    }

    @Test
    void givenUnexpectedException_whenHandled_shouldReturnInternalServerError() {
        Exception exception = new Exception("Unexpected failure");

        ResponseEntity<Map<String, Object>> response =
                handler.handleGeneralException(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(500, response.getBody().get("status"));
        assertEquals("Internal Server Error", response.getBody().get("error"));
        assertEquals("An unexpected server error occurred", response.getBody().get("message"));
    }

    @Test
    void givenBuildResponse_whenInvoked_shouldIncludeStandardFields() throws Exception {
        ResponseEntity<Map<String, Object>> response =
                buildResponse(handler, HttpStatus.BAD_REQUEST, "Custom message", null);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertTrue(body.containsKey("timestamp"));
        assertEquals(400, body.get("status"));
        assertEquals("Bad Request", body.get("error"));
        assertEquals("Custom message", body.get("message"));
    }

    // Invokes the private buildResponse through reflection to assert the standard body shape.
    @SuppressWarnings("SameParameterValue")
    private ResponseEntity<Map<String, Object>> buildResponse(
            GlobalExceptionHandler handler,
            HttpStatus status,
            String message,
            Object details) throws Exception {

        java.lang.reflect.Method method =
                GlobalExceptionHandler.class.getDeclaredMethod(
                        "buildResponse", HttpStatus.class, String.class, Object.class);
        method.setAccessible(true);
        return (ResponseEntity<Map<String, Object>>) method.invoke(handler, status, message, details);
    }
}
