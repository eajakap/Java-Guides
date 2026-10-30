package com.javaguides.java21;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.javaguides.java21.Java21Features.Circle;
import com.javaguides.java21.Java21Features.Rectangle;
import java.util.List;
import org.junit.jupiter.api.Test;

class Java21FeaturesTest {

    @Test
    void recordPatternsWithGuards() {
        assertEquals("point", Java21Features.describe(new Circle(0)));
        assertEquals("square-like rectangle 2.0", Java21Features.describe(new Rectangle(2, 2)));
        assertEquals("rectangle 2.0x3.0", Java21Features.describe(new Rectangle(2, 3)));
    }

    @Test
    void sequencedCollections() {
        assertEquals("a..c reversed=[c, b, a]", Java21Features.firstAndLast(List.of("a", "b", "c")));
    }

    @Test
    void virtualThreads() throws Exception {
        assertEquals(5050, Java21Features.sumWithVirtualThreads(100));
    }
}
