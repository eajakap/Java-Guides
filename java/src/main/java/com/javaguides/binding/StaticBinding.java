package com.javaguides.binding;

/*
Static Binding in Java
In this static binding, the binding can resolve at runtime or compile time. The binding process of all static, 
final and private methods is done at compile time.


What Is Static Binding in Java?
Binding of static, final and private methods is always a static binding because a static binding gives better performance and they cannot be 
overridden and hence will always be accessed by the object of some local class.

Here is an example of static binding:

*/
public class StaticBinding {

	public static class superclass {
		static void print() {
			System.out.println("print in superclass.");
		}

		void printNonStatic() {
			System.out.println("printNonStatic: print in superclass.");
		}
	}

	public static class subclass extends superclass {
		static void print() {
			System.out.println("print in subclass.");
		}

		//@Override
		void printNonStatic() {
			System.out.println("printNonStatic: print in subclass.");
		}
	}

	/*
	 * Output: Print in superclass. Print in superclass.
	 * 
	 * 
	 * In the example above, both cases give the same result:
	 * 
	 * The reference here for subclass and superclass is the same, that is a single
	 * object. Since it cannot be overridden in a subclass, i.e. the superclass and
	 * compiler, it knows and there is no ambiguity.
	 */
	public static void main(String[] args) {
		superclass A = new superclass();
		superclass B = new subclass();
		A.print();
		B.print();
		A.printNonStatic();
		B.printNonStatic();
	}
}
