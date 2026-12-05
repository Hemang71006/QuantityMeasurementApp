package com.quantitymeasurement.repository;

import com.quantitymeasurement.model.QuantityMeasurementEntity;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the persistence contract through a simple in-memory implementation.
 */
class IQuantityMeasurementRepositoryTest {

    // A fresh implementation must expose an empty history.
    @Test
    void givenNewRepository_whenHistoryRequested_shouldBeEmpty() {

        IQuantityMeasurementRepository repository = new InMemoryRepository();

        assertNotNull(repository.getAllMeasurements());
        assertTrue(repository.getAllMeasurements().isEmpty());
    }

    // Saving one entity must make it retrievable.
    @Test
    void givenEntity_whenSaved_shouldBeRetrievable() {

        IQuantityMeasurementRepository repository = new InMemoryRepository();
        QuantityMeasurementEntity entity = createEntity();

        repository.save(entity);

        assertEquals(1, repository.getAllMeasurements().size());
    }

    // The saved entity must be the same instance supplied to the contract.
    @Test
    void givenEntity_whenSaved_shouldPreserveIdentity() {

        IQuantityMeasurementRepository repository = new InMemoryRepository();
        QuantityMeasurementEntity entity = createEntity();

        repository.save(entity);

        assertEquals(entity.getId(), repository.getAllMeasurements().get(0).getId());
    }

    // Multiple saves must preserve insertion order.
    @Test
    void givenMultipleEntities_whenSaved_shouldPreserveOrder() {

        IQuantityMeasurementRepository repository = new InMemoryRepository();
        QuantityMeasurementEntity first = createEntity();
        QuantityMeasurementEntity second = createEntity();

        repository.save(first);
        repository.save(second);

        assertEquals(first.getId(), repository.getAllMeasurements().get(0).getId());
        assertEquals(second.getId(), repository.getAllMeasurements().get(1).getId());
    }

    // The contract must support an empty history after a fresh creation.
    @Test
    void givenNewRepository_whenSizeChecked_shouldReturnZero() {

        IQuantityMeasurementRepository repository = new InMemoryRepository();

        assertEquals(0, repository.getAllMeasurements().size());
    }

    // Helper factory for a valid history entity.
    private QuantityMeasurementEntity createEntity() {
        return new QuantityMeasurementEntity(
                1.0, "LENGTH", "FEET",
                1.0, "LENGTH", "FEET",
                "ADD",
                2.0, "LENGTH", "FEET",
                false, false, null
        );
    }

    // Minimal implementation used to exercise the repository contract.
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
