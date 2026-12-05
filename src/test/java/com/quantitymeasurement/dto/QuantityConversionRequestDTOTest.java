package com.quantitymeasurement.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Project Name : Quantity Measurement App
 * Module : UC17 - Spring Boot Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the conversion request payload used by the REST API.
 */
class QuantityConversionRequestDTOTest {

    // The all-arguments constructor must expose both request fields.
    @Test
    void givenValues_whenConstructed_shouldExposeQuantityAndTargetUnit() {

        QuantityInputDTO input = new QuantityInputDTO(1.0, "LENGTH", "FEET");

        QuantityConversionRequestDTO request =
                new QuantityConversionRequestDTO(input, "INCHES");

        assertSame(input, request.getQuantity());
        assertEquals("INCHES", request.getTargetUnit());
    }

    // The no-arguments constructor must leave fields unset for Jackson.
    @Test
    void givenNoArguments_whenConstructed_shouldLeaveFieldsUnset() {

        QuantityConversionRequestDTO request =
                new QuantityConversionRequestDTO();

        assertNull(request.getQuantity());
        assertNull(request.getTargetUnit());
    }

    // The quantity setter must replace the nested payload.
    @Test
    void givenQuantity_whenSetterApplied_shouldUpdateQuantity() {

        QuantityConversionRequestDTO request =
                new QuantityConversionRequestDTO();

        QuantityInputDTO input = new QuantityInputDTO(5.0, "WEIGHT", "GRAM");
        request.setQuantity(input);

        assertSame(input, request.getQuantity());
    }

    // The target unit setter must replace the requested unit.
    @Test
    void givenTargetUnit_whenSetterApplied_shouldUpdateTargetUnit() {

        QuantityConversionRequestDTO request =
                new QuantityConversionRequestDTO();

        request.setTargetUnit("YARDS");

        assertEquals("YARDS", request.getTargetUnit());
    }

    // The payload must retain a null quantity so validation can reject it.
    @Test
    void givenNullQuantity_whenConstructed_shouldKeepNullForValidation() {

        QuantityConversionRequestDTO request =
                new QuantityConversionRequestDTO(null, "INCHES");

        assertNull(request.getQuantity());
        assertEquals("INCHES", request.getTargetUnit());
    }

    // The payload must retain a null target unit so validation can reject it.
    @Test
    void givenNullTargetUnit_whenConstructed_shouldKeepNullForValidation() {

        QuantityInputDTO input = new QuantityInputDTO(1.0, "LENGTH", "FEET");

        QuantityConversionRequestDTO request =
                new QuantityConversionRequestDTO(input, null);

        assertSame(input, request.getQuantity());
        assertNull(request.getTargetUnit());
    }
}
