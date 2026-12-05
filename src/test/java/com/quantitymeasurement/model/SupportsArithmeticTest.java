package com.quantitymeasurement.model;

import com.quantitymeasurement.interfaces.SupportsArithmetic;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Project Name : Quantity Measurement App
 * Module : UC14 - Temperature Measurement
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the SupportsArithmetic capability contract used by temperature units.
 */
class SupportsArithmeticTest {

    // A lambda can declare arithmetic support.
    @Test
    void givenTrueLambda_whenSupportedCalled_shouldReturnTrue() {

        SupportsArithmetic support = () -> true;

        assertTrue(support.isSupported());
    }

    // A lambda can decline arithmetic support.
    @Test
    void givenFalseLambda_whenSupportedCalled_shouldReturnFalse() {

        SupportsArithmetic support = () -> false;

        assertFalse(support.isSupported());
    }

    // A method reference must satisfy the functional interface.
    @Test
    void givenMethodReference_whenSupportedCalled_shouldReturnReferencedValue() {

        SupportsArithmetic support = SupportsArithmeticTest::alwaysSupported;

        assertTrue(support.isSupported());
    }

    // An anonymous implementation must behave like any other implementation.
    @Test
    void givenAnonymousImplementation_whenSupportedCalled_shouldReturnConfiguredValue() {

        SupportsArithmetic support = new SupportsArithmetic() {
            @Override
            public boolean isSupported() {
                return false;
            }
        };

        assertFalse(support.isSupported());
    }

    // The capability object itself must be usable as a normal reference.
    @Test
    void givenCapabilityInstance_whenChecked_shouldNotBeNull() {

        SupportsArithmetic support = () -> true;

        assertNotNull(support);
    }

    // Helper method used by the method-reference test.
    private static boolean alwaysSupported() {
        return true;
    }
}
