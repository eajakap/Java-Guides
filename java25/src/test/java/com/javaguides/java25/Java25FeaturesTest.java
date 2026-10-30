package com.javaguides.java25;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.javaguides.java25.Java25Features.PositiveAmount;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class Java25FeaturesTest {

    @Test
    void flexibleConstructorBodyValidatesBeforeSuper() {
        assertThrows(IllegalArgumentException.class, () -> new PositiveAmount(BigDecimal.ZERO));
        assertEquals(new BigDecimal("1.50"), new PositiveAmount(new BigDecimal("1.50")).value());
    }

    @Test
    void scopedValuesAreBoundOnlyWithinScope() {
        assertEquals("Hello, anonymous", Java25Features.greetCurrentUser());
        assertEquals("Hello, Ajay", Java25Features.greetAs("Ajay"));
    }
}
