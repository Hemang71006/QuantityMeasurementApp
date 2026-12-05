package com.quantitymeasurement.service;

import com.quantitymeasurement.dto.QuantityDTO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the service contract through a simple stub implementation.
 */
class IQuantityMeasurementServiceTest {

    private final IQuantityMeasurementService service = new StubService();

    // The compare operation must be available through the interface.
    @Test
    void givenCompareRequest_whenInvoked_shouldReturnResult() {

        QuantityDTO result = service.compare(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(1.0, "LENGTH", "FEET")
        );

        assertNotNull(result);
        assertTrue(result.isResult());
    }

    // The convert operation must be available through the interface.
    @Test
    void givenConvertRequest_whenInvoked_shouldReturnResult() {

        QuantityDTO result = service.convert(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                "INCHES"
        );

        assertEquals("CONVERT", result.getOperation());
    }

    // The add operation must be available through the interface.
    @Test
    void givenAddRequest_whenInvoked_shouldReturnResult() {

        QuantityDTO result = service.add(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(1.0, "LENGTH", "FEET")
        );

        assertEquals("ADD", result.getOperation());
    }

    // The subtract operation must be available through the interface.
    @Test
    void givenSubtractRequest_whenInvoked_shouldReturnResult() {

        QuantityDTO result = service.subtract(
                new QuantityDTO(2.0, "LENGTH", "FEET"),
                new QuantityDTO(1.0, "LENGTH", "FEET")
        );

        assertEquals("SUBTRACT", result.getOperation());
    }

    // The divide operation must be available through the interface.
    @Test
    void givenDivideRequest_whenInvoked_shouldReturnResult() {

        QuantityDTO result = service.divide(
                new QuantityDTO(4.0, "LENGTH", "FEET"),
                new QuantityDTO(2.0, "LENGTH", "FEET")
        );

        assertEquals("DIVIDE", result.getOperation());
    }

    // The history operation must return a non-null list.
    @Test
    void givenHistoryRequest_whenInvoked_shouldReturnList() {

        assertNotNull(service.getMeasurementHistory());
    }

    // Minimal service stub used to exercise the interface contract.
    private static final class StubService
            implements IQuantityMeasurementService {

        @Override
        public QuantityDTO compare(QuantityDTO first, QuantityDTO second) {
            return new QuantityDTO(1.0, "LENGTH", "FEET", true, "COMPARE");
        }

        @Override
        public QuantityDTO convert(QuantityDTO quantity, String targetUnit) {
            return new QuantityDTO(12.0, "LENGTH", targetUnit, false, "CONVERT");
        }

        @Override
        public QuantityDTO add(QuantityDTO first, QuantityDTO second) {
            return new QuantityDTO(2.0, "LENGTH", "FEET", false, "ADD");
        }

        @Override
        public QuantityDTO add(
                QuantityDTO first,
                QuantityDTO second,
                String targetUnit) {
            return new QuantityDTO(24.0, "LENGTH", targetUnit, false, "ADD");
        }

        @Override
        public QuantityDTO subtract(QuantityDTO first, QuantityDTO second) {
            return new QuantityDTO(1.0, "LENGTH", "FEET", false, "SUBTRACT");
        }

        @Override
        public QuantityDTO subtract(
                QuantityDTO first,
                QuantityDTO second,
                String targetUnit) {
            return new QuantityDTO(12.0, "LENGTH", targetUnit, false, "SUBTRACT");
        }

        @Override
        public QuantityDTO divide(QuantityDTO first, QuantityDTO second) {
            return new QuantityDTO(2.0, "SCALAR", "RATIO", false, "DIVIDE");
        }

        @Override
        public List<QuantityDTO> getMeasurementHistory() {
            return List.of();
        }
    }
}
