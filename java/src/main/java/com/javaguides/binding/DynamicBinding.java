package com.javaguides.binding;

/*
 * What Is Dynamic Binding in Java? Here is an example of dynamic binding:
 * Dynamic Binding in Java
 * Overriding in Java can be considered the best example of dynamic binding as both parent and child classes have the same method � that is,
 * it doesn�t decide on the method to be called.
 *
 */
public class DynamicBinding {
    public static class superclass {
        void print() {
            System.out.println("print in superclass.");
        }
    }

    public static class subclass extends superclass {
        @Override
        void print() {
            System.out.println("print in subclass.");
        }
    }

    /*
     * Output: Print in superclass. Print in subclass.
     *
     * The output differs because:
     *
     * Methods here are not static. Amid binding, the compiler has no clue as to
     * which print must be called since compiler goes just by referencing variable
     * not by kind of object and along these lines the binding would be deferred to
     * runtime and in this way the comparing adaptation of print will be called in
     * view of a sort on the question.
     */
    public static void main(String[] args) {
        superclass A = new superclass();
        superclass B = new subclass();
        A.print();
        B.print();
    }
}

class A {
    private int a = 1;

    public int getA() {
        return a;
    }

    class B {
        private int b = 2;

        public int getB() {
            return b;
        }
    }

    static class C {
        private int c = 3;

        public int getC() {
            return c;
        }
    }

    public static void main(String[] args) {
        A a = new A();
        B b = a.new B();
        C c = new C();
        System.out.println("a=" + a.getA());
        System.out.println("b=" + b.getB());
        System.out.println("c=" + c.getC());
    }

}
