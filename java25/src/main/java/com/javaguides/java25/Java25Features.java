package com.javaguides.java25;

import module java.base;

/**
 * Java 25 (LTS): module import declarations, instance main methods + java.lang.IO,
 * flexible constructor bodies, scoped values.
 */
public class Java25Features {

    public static final ScopedValue<String> CURRENT_USER = ScopedValue.newInstance();

    public static class PositiveAmount {
        private final BigDecimal value;

        public PositiveAmount(BigDecimal value) {
            // Flexible constructor body: validate before calling super()
            if (value.signum() <= 0) {
                throw new IllegalArgumentException("amount must be positive");
            }
            super();
            this.value = value;
        }

        public BigDecimal value() {
            return value;
        }
    }

    public static String greetCurrentUser() {
        return "Hello, " + (CURRENT_USER.isBound() ? CURRENT_USER.get() : "anonymous");
    }

    public static String greetAs(String user) {
        return ScopedValue.where(CURRENT_USER, user).call(Java25Features::greetCurrentUser);
    }

    // Instance main method: no static, no String[] args required
    void main() {
        // List, Map, BigDecimal etc. come from "import module java.base"
        List<String> langs = List.of("Java", "Kotlin");
        IO.println(langs);
        IO.println(new PositiveAmount(new BigDecimal("9.99")).value());
        IO.println(greetCurrentUser());
        IO.println(greetAs("Ajay"));
    }
}
