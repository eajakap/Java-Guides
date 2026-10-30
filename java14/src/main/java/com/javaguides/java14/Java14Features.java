package com.javaguides.java14;

import java.time.DayOfWeek;

/**
 * Java 14: switch expressions (standard), arrow labels, yield, helpful NullPointerExceptions.
 */
public class Java14Features {

    public static String dayType(DayOfWeek day) {
        return switch (day) {
            case SATURDAY, SUNDAY -> "Weekend";
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "Weekday";
        };
    }

    public static int letterCount(DayOfWeek day) {
        return switch (day) {
            case MONDAY, FRIDAY, SUNDAY -> 6;
            case TUESDAY -> 7;
            default -> {
                int length = day.name().length();
                yield length;
            }
        };
    }

    public static void main(String[] args) {
        for (DayOfWeek day : DayOfWeek.values()) {
            System.out.println(day + " -> " + dayType(day) + ", " + letterCount(day) + " letters");
        }
    }
}
