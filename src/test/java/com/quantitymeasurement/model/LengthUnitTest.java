package com.quantitymeasurement.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Project Name : Quantity Measurement App
 * Module : UC3 - Generic Quantity Length
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the LengthUnit enum used by generic length measurements.
 */
class LengthUnitTest {

    private static final double DELTA = 1e-9;

    // The enum must contain the two units supported by UC3.
    @Test
    void givenLengthUnit_whenValuesRequested_shouldContainFeetAndInches() {

        List<String> names = Arrays.stream(LengthUnit.values())
                .map(Enum::name)
                .toList();

        assertEquals(List.of("FEET", "INCHES"), names);
    }

    // Feet are the base unit and use a factor of one.
    @Test
    void givenFeet_whenConversionFactorRequested_shouldReturnOne() {

        assertEquals(1.0, LengthUnit.FEET.getConversionFactor(), DELTA);
    }

    // Inches are one twelfth of a foot.
    @Test
    void givenInches_whenConversionFactorRequested_shouldReturnOneTwelfth() {

        assertEquals(
                1.0 / 12.0,
                LengthUnit.INCHES.getConversionFactor(),
                DELTA
        );
    }

    // The enum value must resolve from its exact name.
    @Test
    void givenValidName_whenValueOfCalled_shouldReturnMatchingUnit() {

        assertEquals(LengthUnit.FEET, LengthUnit.valueOf("FEET"));
        assertEquals(LengthUnit.INCHES, LengthUnit.valueOf("INCHES"));
    }

    // Unsupported unit names must be rejected.
    @Test
    void givenUnsupportedName_whenValueOfCalled_shouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> LengthUnit.valueOf("YARDS")
        );
    }

    // Enum constants must remain stable and comparable.
    @Test
    void givenSameUnitConstants_whenCompared_shouldBeIdentical() {

        assertEquals(LengthUnit.FEET, LengthUnit.FEET);
        assertEquals(LengthUnit.INCHES, LengthUnit.INCHES);
    }
}
