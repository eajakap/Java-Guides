package com.javaguides.java8;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Java 8: lambdas, method references, Stream API, Optional, java.time.
 */
public class Java8Features {

    public static List<String> upperCaseNamesStartingWith(List<String> names, String prefix) {
        return names.stream()
                .filter(name -> name.startsWith(prefix))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }

    public static String findOrDefault(List<String> names, String name) {
        return Optional.ofNullable(name)
                .filter(names::contains)
                .orElse("unknown");
    }

    public static int ageInYears(LocalDate birthDate, LocalDate today) {
        return Period.between(birthDate, today).getYears();
    }

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Anna", "Charlie");
        System.out.println(upperCaseNamesStartingWith(names, "A"));
        System.out.println(findOrDefault(names, "Zoe"));
        System.out.println(ageInYears(LocalDate.of(1990, 1, 1), LocalDate.now()));
    }
}
