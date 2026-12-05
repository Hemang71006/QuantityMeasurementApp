package com.quantitymeasurement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the serializable measurement history entity.
 */
class QuantityMeasurementEntityTest {

    // The constructor must assign an id and a positive timestamp.
    @Test
    void givenEntity_whenConstructed_shouldAssignIdAndTimestamp() {

        QuantityMeasurementEntity entity = createEntity();

        assertNotNull(entity.getId());
        assertFalse(entity.getId().isBlank());
        assertTrue(entity.getTimestamp() > 0);
    }

    // All input measurement fields must be exposed unchanged.
    @Test
    void givenEntity_whenConstructed_shouldExposeInputFields() {

        QuantityMeasurementEntity entity = createEntity();

        assertEquals(10.0, entity.getFirstValue());
        assertEquals("LENGTH", entity.getFirstMeasurementType());
        assertEquals("FEET", entity.getFirstUnit());
        assertEquals(5.0, entity.getSecondValue());
        assertEquals("LENGTH", entity.getSecondMeasurementType());
        assertEquals("FEET", entity.getSecondUnit());
    }

    // The operation and result fields must be exposed unchanged.
    @Test
    void givenEntity_whenConstructed_shouldExposeOperationAndResult() {

        QuantityMeasurementEntity entity = createEntity();

        assertEquals("ADD", entity.getOperation());
        assertEquals(15.0, entity.getResultValue());
        assertEquals("LENGTH", entity.getResultMeasurementType());
        assertEquals("FEET", entity.getResultUnit());
        assertFalse(entity.isBooleanResult());
        assertFalse(entity.isError());
        assertNull(entity.getMessage());
    }

    // A comparison entity must preserve its boolean result.
    @Test
    void givenComparisonEntity_whenConstructed_shouldExposeBooleanResult() {

        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                1.0, "LENGTH", "FEET",
                12.0, "LENGTH", "INCHES",
                "COMPARE",
                0.0, "SCALAR", "BOOLEAN",
                true, false, null
        );

        assertTrue(entity.isBooleanResult());
        assertFalse(entity.isError());
    }

    // An error entity must preserve the error flag and message.
    @Test
    void givenErrorEntity_whenConstructed_shouldExposeErrorDetails() {

        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                1.0, "LENGTH", "FEET",
                null, null, null,
                "CONVERT",
                0.0, null, null,
                false, true, "Invalid unit"
        );

        assertTrue(entity.isError());
        assertEquals("Invalid unit", entity.getMessage());
        assertNull(entity.getSecondValue());
    }

    // The string representation must contain the operation and identifier.
    @Test
    void givenEntity_whenToStringCalled_shouldContainOperationAndId() {

        QuantityMeasurementEntity entity = createEntity();

        String text = entity.toString();

        assertTrue(text.contains("operation='ADD'"));
        assertTrue(text.contains("id='" + entity.getId() + "'"));
    }

    // Helper factory for a valid length addition entity.
    private QuantityMeasurementEntity createEntity() {
        return new QuantityMeasurementEntity(
                10.0, "LENGTH", "FEET",
                5.0, "LENGTH", "FEET",
                "ADD",
                15.0, "LENGTH", "FEET",
                false, false, null
        );
    }
}
