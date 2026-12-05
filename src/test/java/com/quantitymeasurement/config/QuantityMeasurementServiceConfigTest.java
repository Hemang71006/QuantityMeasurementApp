package com.quantitymeasurement.config;

import com.quantitymeasurement.dto.QuantityDTO;
import com.quantitymeasurement.model.QuantityMeasurementEntity;
import com.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.quantitymeasurement.service.IQuantityMeasurementService;
import com.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC17 - Spring Boot Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Verifies that the legacy service is registered as a Spring bean.
 */
class QuantityMeasurementServiceConfigTest {

    // The configuration class must be registered with Spring.
    @Test
    void givenConfig_whenClassInspected_shouldBeConfiguration() {

        assertTrue(
                QuantityMeasurementServiceConfig.class.isAnnotationPresent(
                        Configuration.class
                )
        );
    }

    // The factory method must be discoverable as a bean producer.
    @Test
    void givenConfig_whenFactoryMethodInspected_shouldBeAnnotatedBean()
            throws NoSuchMethodException {

        assertTrue(
                QuantityMeasurementServiceConfig.class
                        .getMethod(
                                "quantityMeasurementService",
                                IQuantityMeasurementRepository.class
                        )
                        .isAnnotationPresent(Bean.class)
        );
    }

    // The produced bean must be the existing service implementation.
    @Test
    void givenRepository_whenBeanCreated_shouldReturnServiceImplementation() {

        IQuantityMeasurementService service =
                new QuantityMeasurementServiceConfig()
                        .quantityMeasurementService(new StubRepository());

        assertInstanceOf(QuantityMeasurementServiceImpl.class, service);
    }

    // The factory must never return null for a valid repository.
    @Test
    void givenRepository_whenBeanCreated_shouldReturnNonNullService() {

        assertNotNull(
                new QuantityMeasurementServiceConfig()
                        .quantityMeasurementService(new StubRepository())
        );
    }

    // The produced bean must perform real measurement comparisons.
    @Test
    void givenRepository_whenBeanCreated_shouldCompareMeasurements() {

        IQuantityMeasurementService service =
                new QuantityMeasurementServiceConfig()
                        .quantityMeasurementService(new StubRepository());

        QuantityDTO result = service.compare(
                new QuantityDTO(1.0, "LENGTH", "FEET"),
                new QuantityDTO(12.0, "LENGTH", "INCHES")
        );

        assertTrue(result.isResult());
        assertEquals("COMPARE", result.getOperation());
    }

    // Minimal repository used to isolate the configuration test.
    private static final class StubRepository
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
