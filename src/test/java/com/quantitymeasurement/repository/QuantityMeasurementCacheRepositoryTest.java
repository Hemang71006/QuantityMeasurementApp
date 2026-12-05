package com.quantitymeasurement.repository;

import com.quantitymeasurement.model.QuantityMeasurementEntity;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the singleton cache repository without depending on persisted local data.
 */
class QuantityMeasurementCacheRepositoryTest {

    // The singleton accessor must always return a repository.
    @Test
    void givenCacheRepository_whenInstanceRequested_shouldReturnNonNull() {

        assertNotNull(QuantityMeasurementCacheRepository.getInstance());
    }

    // The repository must remain a singleton across calls.
    @Test
    void givenCacheRepository_whenInstanceRequestedTwice_shouldReturnSameObject() {

        assertSame(
                QuantityMeasurementCacheRepository.getInstance(),
                QuantityMeasurementCacheRepository.getInstance()
        );
    }

    // The history accessor must never return null.
    @Test
    void givenCacheRepository_whenHistoryRequested_shouldReturnNonNullList() {

        assertNotNull(
                QuantityMeasurementCacheRepository.getInstance()
                        .getAllMeasurements()
        );
    }

    // Callers must not be able to mutate the repository's internal history.
    @Test
    void givenCacheRepository_whenHistoryModified_shouldThrowException() {

        List<QuantityMeasurementEntity> history =
                QuantityMeasurementCacheRepository.getInstance()
                        .getAllMeasurements();

        assertThrows(
                UnsupportedOperationException.class,
                () -> history.add(null)
        );
    }

    // Each history call must return an independent snapshot list.
    @Test
    void givenCacheRepository_whenHistoryRequestedTwice_shouldReturnIndependentLists() {

        List<QuantityMeasurementEntity> first =
                QuantityMeasurementCacheRepository.getInstance()
                        .getAllMeasurements();

        List<QuantityMeasurementEntity> second =
                QuantityMeasurementCacheRepository.getInstance()
                        .getAllMeasurements();

        assertNotSame(first, second);
    }
}
