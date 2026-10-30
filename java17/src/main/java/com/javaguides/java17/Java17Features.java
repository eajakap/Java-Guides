package com.javaguides.java17;

/**
 * Java 17 (LTS): records, sealed types, pattern matching for instanceof, text blocks.
 */
public class Java17Features {

    public sealed interface Shape permits Circle, Rectangle {
    }

    public record Circle(double radius) implements Shape {
        public Circle {
            if (radius < 0) {
                throw new IllegalArgumentException("radius must be >= 0");
            }
        }
    }

    public record Rectangle(double width, double height) implements Shape {
    }

    public static double area(Shape shape) {
        if (shape instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        } else if (shape instanceof Rectangle r) {
            return r.width() * r.height();
        }
        throw new IllegalStateException("Unknown shape: " + shape);
    }

    public static String toJson(Rectangle rectangle) {
        return """
                {
                  "width": %s,
                  "height": %s
                }""".formatted(rectangle.width(), rectangle.height());
    }

    public static void main(String[] args) {
        System.out.println(area(new Circle(1)));
        System.out.println(area(new Rectangle(2, 3)));
        System.out.println(toJson(new Rectangle(2, 3)));
    }
}
