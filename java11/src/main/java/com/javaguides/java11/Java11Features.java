package com.javaguides.java11;

import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

/**
 * Java 11: new String methods, var in lambda parameters, List.of / Collectors.toUnmodifiableList,
 * java.net.http.HttpClient (see {@link #describeHttpClient()}).
 */
public class Java11Features {

    public static List<String> nonBlankStrippedLines(String text) {
        return text.lines()
                .filter(line -> !line.isBlank())
                .map(String::strip)
                .collect(Collectors.toUnmodifiableList());
    }

    public static String banner(String title) {
        var line = "=".repeat(title.length());
        return line + "\n" + title + "\n" + line;
    }

    public static int add(int a, int b) {
        BiFunction<Integer, Integer, Integer> sum = (var x, var y) -> x + y;
        return sum.apply(a, b);
    }

    public static String describeHttpClient() {
        var client = java.net.http.HttpClient.newHttpClient();
        return client.version().name();
    }

    public static void main(String[] args) {
        System.out.println(nonBlankStrippedLines("  one \n\n  two  \n   "));
        System.out.println(banner("Java 11"));
        System.out.println(add(2, 3));
        System.out.println(describeHttpClient());
        System.out.println(List.of("a", "b", "c"));
    }
}
