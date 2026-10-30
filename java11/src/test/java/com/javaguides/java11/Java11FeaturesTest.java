package com.javaguides.java11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Java11FeaturesTest {

    @Test
    void usesNewStringMethods() {
        assertEquals(List.of("one", "two"), Java11Features.nonBlankStrippedLines("  one \n\n  two  \n   "));
        assertEquals("==\nhi\n==", Java11Features.banner("hi"));
    }

    @Test
    void varInLambdaParameters() {
        assertEquals(5, Java11Features.add(2, 3));
    }
}
