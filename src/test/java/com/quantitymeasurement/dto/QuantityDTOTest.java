package com.quantitymeasurement.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the quantity data transfer object used between application layers.
 */
class QuantityDTOTest {

    // The three-argument constructor initializes the measurement fields.
    @Test
    void givenMeasurementValues_whenConstructed_shouldExposeValues() {

        QuantityDTO dto = new QuantityDTO(2.5, "LENGTH", "FEET");

        assertEquals(2.5, dto.getValue());
        assertEquals("LENGTH", dto.getMeasurementType());
        assertEquals("FEET", dto.getUnit());
        assertFalse(dto.hasError());
    }

    // The result constructor records the boolean comparison result and operation.
    @Test
    void givenResult_whenConstructed_shouldExposeResultAndOperation() {

        QuantityDTO dto = new QuantityDTO(1.0, "LENGTH", "FEET", true, "COMPARE");

        assertTrue(dto.isResult());
        assertTrue(dto.getResult());
        assertEquals("COMPARE", dto.getOperation());
    }

    // The error constructor records the error flag and message.
    @Test
    void givenError_whenConstructed_shouldExposeErrorMessage() {

        QuantityDTO dto = new QuantityDTO(true, "Invalid unit", "CONVERT");

        assertTrue(dto.hasError());
        assertEquals("Invalid unit", dto.getMessage());
        assertEquals("CONVERT", dto.getOperation());
    }

    // Setters must update all mutable fields.
    @Test
    void givenSetters_whenApplied_shouldUpdateFields() {

        QuantityDTO dto = new QuantityDTO(0.0, "LENGTH", "FEET");

        dto.setValue(7.0);
        dto.setMeasurementType("WEIGHT");
        dto.setUnit("GRAM");
        dto.setResult(true);
        dto.setError(false);
        dto.setMessage("ok");
        dto.setOperation("ADD");

        assertEquals(7.0, dto.getValue());
        assertEquals("WEIGHT", dto.getMeasurementType());
        assertEquals("GRAM", dto.getUnit());
        assertTrue(dto.isResult());
        assertFalse(dto.hasError());
        assertEquals("ok", dto.getMessage());
        assertEquals("ADD", dto.getOperation());
    }

    // A successful DTO must render its measurement fields.
    @Test
    void givenSuccessfulDto_whenToStringCalled_shouldContainMeasurementData() {

        QuantityDTO dto = new QuantityDTO(1.0, "LENGTH", "FEET", false, "ADD");

        String text = dto.toString();

        assertTrue(text.contains("value=1.0"));
        assertTrue(text.contains("measurementType='LENGTH'"));
        assertTrue(text.contains("unit='FEET'"));
        assertTrue(text.contains("operation='ADD'"));
    }

    // An error DTO must render its error message instead of measurement data.
    @Test
    void givenErrorDto_whenToStringCalled_shouldContainErrorMessage() {

        QuantityDTO dto = new QuantityDTO(true, "Unsupported unit", "CONVERT");

        String text = dto.toString();

        assertTrue(text.contains("error=true"));
        assertTrue(text.contains("Unsupported unit"));
        assertTrue(text.contains("operation='CONVERT'"));
    }

    // The error flag must default to false for successful DTOs.
    @Test
    void givenSuccessfulDto_whenErrorChecked_shouldReturnFalse() {

        QuantityDTO dto = new QuantityDTO(3.0, "VOLUME", "LITRE");

        assertFalse(dto.hasError());
    }
}
