package com.javaguides.java21;

import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

/**
 * Java 21 (LTS): pattern matching for switch, record patterns, sequenced collections, virtual threads.
 */
public class Java21Features {

    public sealed interface Shape permits Circle, Square, Rectangle {
    }

    public record Circle(double radius) implements Shape {
    }

    public record Square(double side) implements Shape {
    }

    public record Rectangle(double width, double height) implements Shape {
    }

    public static String describe(Shape shape) {
        return switch (shape) {
            case Circle(double r) when r == 0 -> "point";
            case Circle(double r) -> "circle r=" + r;
            case Square(double s) -> "square s=" + s;
            case Rectangle(double w, double h) when w == h -> "square-like rectangle " + w;
            case Rectangle(double w, double h) -> "rectangle " + w + "x" + h;
        };
    }

    public static String firstAndLast(SequencedCollection<String> items) {
        return items.getFirst() + ".." + items.getLast() + " reversed=" + items.reversed();
    }

    public static int sumWithVirtualThreads(int n) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var futures = IntStream.rangeClosed(1, n)
                    .mapToObj(i -> executor.submit(() -> i))
                    .toList();
            int sum = 0;
            for (var future : futures) {
                sum += future.get();
            }
            return sum;
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(describe(new Rectangle(2, 3)));
        System.out.println(firstAndLast(new ArrayList<>(List.of("a", "b", "c"))));
        System.out.println(sumWithVirtualThreads(10_000));
    }
}
