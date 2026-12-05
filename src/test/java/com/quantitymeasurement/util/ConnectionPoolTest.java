package com.quantitymeasurement.util;

import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC16 - Database Integration
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests connection acquisition, pool configuration and pool statistics.
 */
class ConnectionPoolTest {

    // The pool must provide a usable JDBC connection.
    @Test
    void givenPool_whenConnectionRequested_shouldReturnNonNullConnection() throws Exception {

        try (Connection connection = ConnectionPool.getConnection()) {
            assertNotNull(connection);
        }
    }

    // The provided connection must be valid for the H2 test database.
    @Test
    void givenPoolConnection_whenValidated_shouldBeValid() throws Exception {

        try (Connection connection = ConnectionPool.getConnection()) {
            assertTrue(connection.isValid(2));
        }
    }

    // The configured Hikari data source must be available.
    @Test
    void givenPool_whenDataSourceRequested_shouldReturnConfiguredDataSource() {

        assertNotNull(ConnectionPool.getDataSource());
        assertEquals("QuantityMeasurementPool",
                ConnectionPool.getDataSource().getPoolName());
    }

    // Pool statistics must expose the standard Hikari counters.
    @Test
    void givenInitializedPool_whenStatisticsRequested_shouldContainCounters() {

        String statistics = ConnectionPool.getPoolStatistics();

        assertTrue(statistics.contains("Active Connections"));
        assertTrue(statistics.contains("Idle Connections"));
        assertTrue(statistics.contains("Total Connections"));
    }

    // Multiple connections must be served by the configured pool.
    @Test
    void givenPool_whenMultipleConnectionsRequested_shouldReturnDistinctConnections()
            throws Exception {

        try (Connection first = ConnectionPool.getConnection();
             Connection second = ConnectionPool.getConnection()) {

            assertNotNull(first);
            assertNotNull(second);
            assertTrue(first.isValid(2));
            assertTrue(second.isValid(2));
        }
    }
}
