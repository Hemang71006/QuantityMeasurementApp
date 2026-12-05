package com.quantitymeasurement.service;

import com.quantitymeasurement.dto.QuantityDTO;
import com.quantitymeasurement.exception.QuantityMeasurementException;
import com.quantitymeasurement.model.QuantityMeasurementEntity;
import com.quantitymeasurement.repository.IQuantityMeasurementRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests business operations, validation and history persistence of the service layer.
 */
class QuantityMeasurementServiceImplTest {

    private InMemoryRepository repository;
    private QuantityMeasurementServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = new InMemoryRepository();
        service = new QuantityMeasurementServiceImpl(repository);
    }

    // A null repository must be rejected.
    @Test
    void givenNullRepository_whenServiceCreated_shouldThrowException() {

        assertThrows(
                QuantityMeasurementException.class,
                () -> new QuantityMeasurementServiceImpl(null)
        );
    }

    // Equal length measurements must compare as true.
    @Test
    void givenEquivalentMeasurements_whenCompared_shouldReturnTrue() {

        QuantityDTO result = service.compare(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(12.0, "LENGTH", "INCHES")
        );

        assertFalse(result.hasError());
        assertTrue(result.isResult());
        assertEquals("COMPARE", result.getOperation());
    }

    // Different length measurements must compare as false.
    @Test
    void givenDifferentMeasurements_whenCompared_shouldReturnFalse() {

        QuantityDTO result = service.compare(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(2.0, "LENGTH", "FEET")
        );

        assertFalse(result.hasError());
        assertFalse(result.isResult());
    }

    // Conversion must return the value in the requested target unit.
    @Test
    void givenFeet_whenConvertedToInches_shouldReturnTwelve() {

        QuantityDTO result = service.convert(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                "INCHES"
        );

        assertFalse(result.hasError());
        assertEquals(12.0, result.getValue(), 1e-9);
        assertEquals("INCHES", result.getUnit());
    }

    // Addition must use the first operand's unit when no target is supplied.
    @Test
    void givenFeetAndInches_whenAdded_shouldReturnTwoFeet() {

        QuantityDTO result = service.add(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(12.0, "LENGTH", "INCHES")
        );

        assertFalse(result.hasError());
        assertEquals(2.0, result.getValue(), 1e-9);
        assertEquals("FEET", result.getUnit());
    }

    // Addition with a target unit must express the result in that unit.
    @Test
    void givenFeetAndInches_whenAddedWithTarget_shouldReturnInches() {

        QuantityDTO result = service.add(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(12.0, "LENGTH", "INCHES"),
                "INCHES"
        );

        assertFalse(result.hasError());
        assertEquals(24.0, result.getValue(), 1e-9);
        assertEquals("INCHES", result.getUnit());
    }

    // Subtraction must return the difference in the first operand's unit.
    @Test
    void givenFeetMeasurements_whenSubtracted_shouldReturnDifference() {

        QuantityDTO result = service.subtract(
                new QuantityDTO(5.0, "LENGTH", "FEET"),
                new QuantityDTO(2.0, "LENGTH", "FEET")
        );

        assertFalse(result.hasError());
        assertEquals(3.0, result.getValue(), 1e-9);
    }

    // Division must return a dimensionless scalar ratio.
    @Test
    void givenFeetMeasurements_whenDivided_shouldReturnRatio() {

        QuantityDTO result = service.divide(
                new QuantityDTO(6.0, "LENGTH", "FEET"),
                new QuantityDTO(2.0, "LENGTH", "FEET")
        );

        assertFalse(result.hasError());
        assertEquals(3.0, result.getValue(), 1e-9);
        assertEquals("SCALAR", result.getMeasurementType());
        assertEquals("RATIO", result.getUnit());
    }

    // An unsupported unit must be converted into an error response.
    @Test
    void givenInvalidUnit_whenConverted_shouldReturnErrorDto() {

        QuantityDTO result = service.convert(
                new QuantityDTO(1.0, "LENGTH", "METERS"),
                "INCHES"
        );

        assertTrue(result.hasError());
        assertTrue(result.getMessage().contains("Invalid unit"));
    }

    // History must contain the saved operation after a successful call.
    @Test
    void givenSuccessfulOperation_whenHistoryRequested_shouldContainEntry() {

        service.add(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(1.0, "LENGTH", "FEET")
        );

        assertEquals(1, repository.getAllMeasurements().size());
        assertEquals(1, service.getMeasurementHistory().size());
    }

    // Minimal in-memory repository used to isolate service tests.
    private static final class InMemoryRepository
            implements IQuantityMeasurementRepository {

        private final List<QuantityMeasurementEntity> entities =
                new ArrayList<>();

        @Override
        public void save(QuantityMeasurementEntity entity) {
            entities.add(entity);
        }

        @Override
        public List<QuantityMeasurementEntity> getAllMeasurements() {
            return List.copyOf(entities);
        }
    }
}
