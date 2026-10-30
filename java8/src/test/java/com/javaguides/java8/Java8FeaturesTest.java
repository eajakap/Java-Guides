package com.javaguides.java8;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class Java8FeaturesTest {

    private final List<String> names = Arrays.asList("Alice", "Bob", "Anna");

    @Test
    void filtersAndMapsWithStreams() {
        assertEquals(Arrays.asList("ALICE", "ANNA"), Java8Features.upperCaseNamesStartingWith(names, "A"));
    }

    @Test
    void optionalFallsBackToDefault() {
        assertEquals("Bob", Java8Features.findOrDefault(names, "Bob"));
        assertEquals("unknown", Java8Features.findOrDefault(names, null));
    }

    @Test
    void computesAgeWithJavaTime() {
        assertEquals(30, Java8Features.ageInYears(LocalDate.of(1990, 6, 1), LocalDate.of(2020, 6, 1)));
    }
}
