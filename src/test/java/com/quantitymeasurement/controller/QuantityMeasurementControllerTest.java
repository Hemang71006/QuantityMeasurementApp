package com.quantitymeasurement.controller;

import com.quantitymeasurement.dto.QuantityDTO;
import com.quantitymeasurement.service.IQuantityMeasurementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests controller delegation to the quantity measurement service.
 */
class QuantityMeasurementControllerTest {

    private QuantityDTO response;
    private QuantityMeasurementController controller;

    @BeforeEach
    void setUp() {
        response = new QuantityDTO(3.0, "LENGTH", "FEET", false, "ADD");
        controller = new QuantityMeasurementController(new StubService(response));
    }

    // A null service must be rejected at construction time.
    @Test
    void givenNullService_whenControllerCreated_shouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityMeasurementController(null)
        );
    }

    // Compare requests must be delegated and returned unchanged.
    @Test
    void givenCompareRequest_whenHandled_shouldReturnServiceResult() {

        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(12.0, "LENGTH", "INCHES");

        assertSame(response, controller.compare(first, second));
    }

    // Convert requests must be delegated and returned unchanged.
    @Test
    void givenConvertRequest_whenHandled_shouldReturnServiceResult() {

        QuantityDTO quantity = new QuantityDTO(1.0, "LENGTH", "FEET");

        assertSame(response, controller.convert(quantity, "INCHES"));
    }

    // Add requests must be delegated and returned unchanged.
    @Test
    void givenAddRequest_whenHandled_shouldReturnServiceResult() {

        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(1.0, "LENGTH", "FEET");

        assertSame(response, controller.add(first, second));
    }

    // Add-with-target requests must be delegated and returned unchanged.
    @Test
    void givenAddWithTargetRequest_whenHandled_shouldReturnServiceResult() {

        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(1.0, "LENGTH", "FEET");

        assertSame(response, controller.add(first, second, "INCHES"));
    }

    // Subtract requests must be delegated and returned unchanged.
    @Test
    void givenSubtractRequest_whenHandled_shouldReturnServiceResult() {

        QuantityDTO first = new QuantityDTO(5.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(2.0, "LENGTH", "FEET");

        assertSame(response, controller.subtract(first, second));
    }

    // Divide requests must be delegated and returned unchanged.
    @Test
    void givenDivideRequest_whenHandled_shouldReturnServiceResult() {

        QuantityDTO first = new QuantityDTO(6.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(2.0, "LENGTH", "FEET");

        assertSame(response, controller.divide(first, second));
    }

    // History requests must be delegated without modification.
    @Test
    void givenHistoryRequest_whenHandled_shouldReturnServiceHistory() {

        assertEquals(1, controller.getMeasurementHistory().size());
    }

    // Minimal service stub used to verify controller delegation.
    private static final class StubService
            implements IQuantityMeasurementService {

        private final QuantityDTO result;

        private StubService(QuantityDTO result) {
            this.result = result;
        }

        @Override
        public QuantityDTO compare(QuantityDTO first, QuantityDTO second) {
            return result;
        }

        @Override
        public QuantityDTO convert(QuantityDTO quantity, String targetUnit) {
            return result;
        }

        @Override
        public QuantityDTO add(QuantityDTO first, QuantityDTO second) {
            return result;
        }

        @Override
        public QuantityDTO add(
                QuantityDTO first,
                QuantityDTO second,
                String targetUnit) {
            return result;
        }

        @Override
        public QuantityDTO subtract(QuantityDTO first, QuantityDTO second) {
            return result;
        }

        @Override
        public QuantityDTO subtract(
                QuantityDTO first,
                QuantityDTO second,
                String targetUnit) {
            return result;
        }

        @Override
        public QuantityDTO divide(QuantityDTO first, QuantityDTO second) {
            return result;
        }

        @Override
        public List<QuantityDTO> getMeasurementHistory() {
            return List.of(result);
        }
    }
}
