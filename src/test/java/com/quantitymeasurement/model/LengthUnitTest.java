package com.quantitymeasurement.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Project Name : Quantity Measurement App
 * Module : UC5 - Unit-to-Unit Conversion
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the LengthUnit enum used as the source of conversion factors.
 */
class LengthUnitTest {

    private static final double DELTA = 1e-9;

    // All length units used by conversion must be present.
    @Test
    void givenLengthUnit_whenValuesRequested_shouldContainFourSupportedUnits() {

        List<String> names = Arrays.stream(LengthUnit.values())
                .map(Enum::name)
                .toList();

        assertEquals(
                List.of("FEET", "INCHES", "YARDS", "CENTIMETERS"),
                names
        );
    }

    // Feet are the base unit.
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

    // Yards are three feet.
    @Test
    void givenYards_whenConversionFactorRequested_shouldReturnThree() {

        assertEquals(3.0, LengthUnit.YARDS.getConversionFactor(), DELTA);
    }

    // Centimeters follow the documented inch relationship.
    @Test
    void givenCentimeters_whenConversionFactorRequested_shouldMatchInchDefinition() {

        assertEquals(
                0.393701 / 12.0,
                LengthUnit.CENTIMETERS.getConversionFactor(),
                DELTA
        );
    }

    // Unsupported units must be rejected.
    @Test
    void givenUnsupportedName_whenValueOfCalled_shouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> LengthUnit.valueOf("METERS")
        );
    }
}
