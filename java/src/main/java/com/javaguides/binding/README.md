# Static Binding vs. Dynamic Binding in Java

*Binding* connects a method call to the method body that runs. Java does this
either at compile time (**static binding**) or at runtime (**dynamic binding**).

## Static binding (compile time)

The compiler picks the method from the **declared type of the reference**, not
from the actual object.

Calls to these methods are always statically bound, because they cannot be overridden:

- `static` methods
- `private` methods
- `final` methods

Overloaded methods are also resolved statically: the compiler chooses the
overload from the declared argument types.

## Dynamic binding (runtime)

For overridable instance methods, the JVM picks the method from the **runtime
type of the object**. Method overriding is the classic example: a parent and a
child class both declare `print()`, and the object decides which one runs.

## Examples

Both are in [`StaticBinding.java`](StaticBinding.java).

### `StaticBinding`: static methods are hidden, not overridden

```java
superclass A = new superclass();
superclass B = new subclass();
A.print();          // static
B.print();          // static
A.printNonStatic(); // instance
B.printNonStatic(); // instance
```

Output:

```
print in superclass.
print in superclass.
printNonStatic: print in superclass.
printNonStatic: print in subclass.
```

`B.print()` runs the superclass version even though `B` is a `subclass` object,
because `print()` is `static` and `B` is declared as `superclass`.
`printNonStatic()` is an instance method that `subclass` overrides, so
`B.printNonStatic()` runs the subclass version.

### `DynamicBinding`: overridden instance methods

```java
superclass A = new superclass();
superclass B = new subclass();
A.print();
B.print();  
```

Output:

```
print in superclass.
print in subclass.
```

Both references are declared as `superclass`, but `print()` is an overridden
instance method, so the JVM uses the runtime type of each object.

## Key points

| | Static binding | Dynamic binding |
|---|---|---|
| When it happens | Compile time | Runtime |
| Decided by | Declared type of the reference | Actual type of the object |
| Applies to | `static`, `private`, `final` methods; overloaded methods | Overridden instance methods |
| Also called | Early binding | Late binding |

Fields are never dynamically bound. `ref.field` always uses the declared type
of `ref`.
        