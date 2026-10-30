package com.javaguides.java14;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.DayOfWeek;
import org.junit.jupiter.api.Test;

class Java14FeaturesTest {

    @Test
    void switchExpressionReturnsValue() {
        assertEquals("Weekend", Java14Features.dayType(DayOfWeek.SUNDAY));
        assertEquals("Weekday", Java14Features.dayType(DayOfWeek.WEDNESDAY));
    }

    @Test
    void yieldFromBlock() {
        for (DayOfWeek day : DayOfWeek.values()) {
            assertEquals(day.name().length(), Java14Features.letterCount(day));
        }
    }
}
