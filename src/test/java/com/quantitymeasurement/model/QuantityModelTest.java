package com.quantitymeasurement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Project Name : Quantity Measurement App
 * Module : UC15 - N-Tier Architecture
 * Author : Hemang
 * Date : 15-11-2026
 * Description : Tests the internal mutable quantity model and its conversion to a domain quantity.
 */
class QuantityModelTest {

    // The constructor must expose the supplied value and unit.
    @Test
    void givenValues_whenConstructed_shouldExposeValueAndUnit() {

        QuantityModel<LengthUnit> model =
                new QuantityModel<>(2.0, LengthUnit.FEET);

        assertEquals(2.0, model.getValue());
        assertEquals(LengthUnit.FEET, model.getUnit());
    }

    // Setters must update the mutable value and unit.
    @Test
    void givenSetters_whenApplied_shouldUpdateModel() {

        QuantityModel<LengthUnit> model =
                new QuantityModel<>(2.0, LengthUnit.FEET);

        model.setValue(6.0);
        model.setUnit(LengthUnit.INCHES);

        assertEquals(6.0, model.getValue());
        assertEquals(LengthUnit.INCHES, model.getUnit());
    }

    // The model must convert into an equivalent generic quantity.
    @Test
    void givenModel_whenConvertedToQuantity_shouldPreserveValueAndUnit() {

        QuantityModel<LengthUnit> model =
                new QuantityModel<>(3.0, LengthUnit.YARDS);

        Quantity<LengthUnit> quantity = model.toQuantity();

        assertEquals(3.0, quantity.getValue());
        assertEquals(LengthUnit.YARDS, quantity.getUnit());
    }

    // A null unit must be rejected when the model is converted.
    @Test
    void givenNullUnit_whenConvertedToQuantity_shouldThrowException() {

        QuantityModel<LengthUnit> model = new QuantityModel<>(1.0, null);

        assertThrows(
                IllegalArgumentException.class,
                model::toQuantity
        );
    }

    // The string representation must expose the model fields.
    @Test
    void givenModel_whenToStringCalled_shouldContainValueAndUnit() {

        QuantityModel<LengthUnit> model =
                new QuantityModel<>(4.5, LengthUnit.CENTIMETERS);

        String text = model.toString();

        assertEquals("QuantityModel{value=4.5, unit=CENTIMETERS}", text);
    }
}
