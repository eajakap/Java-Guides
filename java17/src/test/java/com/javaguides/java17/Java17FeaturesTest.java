package com.javaguides.java17;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.javaguides.java17.Java17Features.Circle;
import com.javaguides.java17.Java17Features.Rectangle;
import org.junit.jupiter.api.Test;

class Java17FeaturesTest {

    @Test
    void patternMatchingInstanceof() {
        assertEquals(6.0, Java17Features.area(new Rectangle(2, 3)));
        assertEquals(Math.PI, Java17Features.area(new Circle(1)), 1e-9);
    }

    @Test
    void recordCompactConstructorValidates() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(-1));
    }

    @Test
    void recordsHaveValueEquality() {
        assertEquals(new Rectangle(1, 2), new Rectangle(1, 2));
    }

    @Test
    void textBlockFormatting() {
        assertEquals("{\n  \"width\": 2.0,\n  \"height\": 3.0\n}", Java17Features.toJson(new Rectangle(2, 3)));
    }
}
