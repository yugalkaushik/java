# Java and OOP

Java basics, how Java runs, syntax, methods, input/output, all OOP concepts, exceptions, lambdas.

# Part 1: Java Basics

## 1. What is Java?

- High level, object-oriented, platform independent
- Motto: **Write once, run anywhere**
- Statically typed (types are checked at compile time)
- Compiled + interpreted (hybrid)

### JVM, JRE, JDK

```
JDK = JRE + compiler (javac) + tools     -> needed to write and compile Java
  JRE = JVM + libraries                  -> needed to run Java programs
    JVM = runs bytecode                  -> makes Java platform independent
```

- **JVM (Java Virtual Machine):** runs bytecode, makes Java platform independent
- **JRE (Java Runtime Environment):** JVM + libraries, needed to run Java programs
- **JDK (Java Development Kit):** JRE + compiler (javac) + tools, needed to write and compile Java

### How Java runs

```
 yourfile.java   (source code, human written)
      |
      |  javac compiler
      v
 yourfile.class  (bytecode, NOT machine code)
      |
      |  JVM reads it
      v
 Interpreter / JIT compiler
      |
      v
 Machine code    (runs on OS)
```

- `.java` is source code (human written)
- `javac` compiles it into a `.class` file (bytecode, not machine code)
- Bytecode is platform independent, the same `.class` runs on any OS that has a JVM
- JVM converts bytecode into native machine code at runtime
- Only the JVM is OS specific, not your code

### Class Loader

- Loads `.class` files into JVM memory

### JVM Memory

```
JVM Memory
 |-- Heap         -> objects
 |-- Stack        -> method calls, local variables
 |-- Method Area  -> class metadata
```

### Garbage Collector (GC)

- Automatically manages heap memory

### File and Naming Rules

1. File name must match the public class name exactly. Class `HelloWorld` goes in `HelloWorld.java`
2. Only one public class per file
3. You can have multiple non-public classes in the same file
4. Java is case-sensitive

---

## 2. Anatomy of a Java Program

```java
package com.example.myApp;      // optional
import java.util.Scanner;       // optional, brings in other classes

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

`public static void main(String[] args)`

| Part | Meaning |
| --- | --- |
| `public` | JVM must access it from outside the class |
| `static` | JVM calls it without creating an object of the class |
| `void` | returns nothing |
| `main` | method name |
| `String[] args` | array to receive command line arguments |

- `System.out.println` prints and goes to a new line
- `System.out.print` prints with no new line

### Compilation and Execution

```
javac HelloWorld.java   -> compiles, creates HelloWorld.class
java HelloWorld         -> runs it
```

### Access Modifiers (controls visibility)

| Modifier | Who can access |
| --- | --- |
| `public` | everywhere |
| `protected` | same package + subclasses |
| (default, no keyword) | same package only |
| `private` | same class only |

---

## 3. Variables and Types

### Primitive types

Primitives are not objects and don't have any methods. They hold raw values directly in memory rather than references to heap objects.

| Type | Size | Use |
| --- | --- | --- |
| `byte` | 1 byte | tiny numbers, saves memory |
| `short` | 2 bytes | small numbers, rarely used in practice |
| `int` | 4 bytes | default choice for whole numbers |
| `long` | 8 bytes | very large numbers |
| `float` | 4 bytes | less precise, cast required |
| `double` | 8 bytes | more precise, default floating type |
| `char` | 2 bytes | single character, use single quotes |
| `boolean` |  | true / false, result type of every comparison operator |

```java
double d = 4.5;
float f = (float) 4.5;
f = 4.5f;
```

### String (non-primitive)

```java
String s1 = new String("Who let the dogs out");
String s2 = "Yugal Kaulik";
```

Both work for String even though String is non-primitive.

---

## 4. Conditionals

Conditionals rely on boolean values (true / false).

```java
int a = 4;
boolean b = a == 4;   // b is true here
```

Take `a = 2, b = 4`:

| Operator | Meaning | Example | Result |
| --- | --- | --- | --- |
| `<` | less than | a < b | true |
| `>` | greater than | a > b | false |
| `<=` | less than or equal to | a <= 4 | true |
| `>=` | greater than or equal to | b >= 6 | false |
| `==` | equal to | a == b | false |
| `!=` | not equal to | a != b | true |
| `\|\|` | logical OR | a > b \|\| a < b | true |
| `&&` | logical AND | 3 < a && a < b | true |
| `!` | logical NOT | !result | flips true/false |

### == vs .equals() (only for non-primitive)

- `==` checks if two variables point to the **same object in memory** (identity)
- `equals()` checks if two objects are **logically equal** (same content / value)

```java
// Example 1
String a = new String("WoW");
String b = new String("WoW");
String sameA = a;

boolean r1 = a == b;        // false, different objects in memory
boolean r2 = a.equals(b);   // true, content same
boolean r3 = a == sameA;    // true, same object

// Example 2
String x = "WoW";
String y = "WoW";
boolean r4 = x == y;        // true
```

`new` always creates a fresh object.

> **Extra:** In Example 2, both literals point to the same object because Java keeps string literals in a shared area called the **String Pool**. That is why `==` gives true there. For comparing text, always use `equals()`.

---

## 5. Functions (Methods)

- In Java every function must live inside a class, there is no such thing as a standalone function
- Functions in Java are called **methods**

```java
public class Main {
    public static void foo() {
        // method body
    }
}
```

**static**

- A static method belongs to the class, not to any particular object
- Can be called without creating an object: `Main.foo();`

**void**

- Return type that does not return anything
- `return;` can be used to exit early from a function

### Arguments

- Passed **by value** in Java
- When you call a method, the argument's value is copied into the method's parameter
- Changing the parameter inside the method does not affect the original variable

**What gets copied depends on type**

- **Primitive:** the actual data is copied
- **Object:** the reference is copied, not the object. So for objects, the function can affect the original object

```
Primitive:   main: x = 5  --copy-->  method: x = 5      (separate copies)
Object:      main: ref ----+
                           +--> [ object on heap ]       (both refs point to the same object)
             method: ref --+
```

### Static vs Non-static methods

| Static methods | Non-static methods |
| --- | --- |
| belong to the class | belong to objects (instances of the class) |
| called using `ClassName.methodName()` | can access and modify the fields of a specific object |
| cannot directly access instance fields | cannot be called on the class itself |

---

## 6. Input / Output

- How a program reads data in and sends data out
- Java handles this through the concept of a **stream**

### Stream

A sequence of data flowing from a source to a destination.

```
 Source  ------ data flows ------>  Destination
(keyboard / file)                  (screen / file)
```

Based on what type of data is being moved, Java splits I/O in two categories:

1. **Byte stream:** raw binary data (images, videos, any file byte-by-byte)
2. **Character stream:** text data (handles character encoding like UTF-8)

Working with text -> use character stream. Working with binary data -> use byte stream.

### Scanner

```java
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();                  // reads a single int

for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();             // reads n space-separated ints
}
```

| Method | Reads |
| --- | --- |
| `next()` | one word |
| `nextLine()` | full line |
| `nextInt()` | an int |
| `nextLong()` | a long |
| `nextDouble()` | a double |
| `nextFloat()` | a float |

### BufferedReader

- Java class that reads text input efficiently by buffering
- It reads a large chunk of data into memory at once instead of reading one character at a time
- Much faster than Scanner for large inputs

```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

public static void main(String[] args) throws IOException {
    // code
}
```

- `readLine()` reads one full line and returns it as a String. Everything comes back as String and we need to manually convert it
- `readLine()` throws IOException, so add `throws IOException`

**Read single number**

```java
int n = Integer.parseInt(br.readLine().trim());
```

**Read space separated numbers on one line**

```java
String[] tokens = br.readLine().trim().split("\\s+");
int[] arr = new int[n];
for (int i = 0; i < n; i++) {
    arr[i] = Integer.parseInt(tokens[i]);
}
```

---

# Part 2: OOP and Core Java

## 7. Objects and Classes

- Everything in Java lives in classes
- Java programs are built from classes and objects
- An object holds **state**, data stored inside it
- This state is made up of **fields** (member variables)

```java
class Point {      // blueprint with two fields x and y
    int x;
    int y;
}
```

```
   class Point (blueprint)
          |
          |  new Point()
          v
   +-------------+   +-------------+
   | p1          |   | p2          |
   | x = 3       |   | x = 0       |
   | y = 6       |   | y = 0       |
   +-------------+   +-------------+
       objects (each has its own state)
```

### Creating an object

```java
Point p = new Point();   // creates an empty object
```

### Custom constructor

```java
class Point {
    int x;
    int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
```

> **Note:** When a custom constructor is defined, the default constructor disappears.

### Multiple constructors

```java
Point() {
    this(0, 0);    // this calls the other constructor with 0, 0 values
}
```

### Accessing fields on an object

Use dot notation: `object.field`

```java
p.x = 3;
p.y = 6;
```

### Methods on a class

```java
class Point {
    // fields + constructors

    void printPoint() {
        System.out.println("(" + x + "," + y + ")");
    }

    Point center(Point other) {        // takes another point as parameter, returns a Point
        return new Point((x + other.x) / 2, (y + other.y) / 2);
    }
}
```

### Common conventions

- Fields -> usually private
- Constructor -> usually public
- Methods -> mixed

---

## 8. Nested Classes

Nested classes are classes defined inside another class.

1. **Static nested class**
   - Does not need an instance of the outer class to be created
2. **Inner class**
   - No `static` keyword
   - Tied to an instance of the outer class, needs an outer object to exist
3. **Local class**
   - Defined inside a method body
   - Scope is limited to that method only

---

## 9. Encapsulation

- Bundling data (fields) + methods that operate on that data into one class, while hiding internal details from outside access

**Why it's needed**

- Public fields = no control. Anyone can set invalid / garbage values directly
- No way to add validation or rules when a value changes

**How it's achieved**

- Make fields `private` -> hides direct access
- Provide public getters / setters -> controlled access points

```java
class Account {
    private int balance;                 // hidden

    public int getBalance() {            // getter
        return balance;
    }

    public void setBalance(int b) {      // setter, can add rules
        if (b >= 0) balance = b;
    }
}
```

---

## 10. Inheritance

- Allows one class (**subclass**) to adopt all **non-private fields and methods** of another class (**superclass**)
- Subclasses are also called **derived classes**
- Uses the keyword `extends`
- A subclass can itself become a superclass for further subclasses

```java
class BankVaultDoor extends Door {
}
```

```
   Door              (superclass)
    ^
    |  extends
 BankVaultDoor       (subclass)
```

### Using inherited members

- A subclass can use superclass methods/fields as-is, without rewriting them
- A subclass can also **override** them: replace or extend the behavior

### Overriding methods

- Redefining a method in a subclass with the same signature as in the superclass but a different implementation
- Method name, return type and parameters must match exactly

### Calling the superclass version: `super`

Use `super` to call the superclass's version of a method or constructor from within the subclass.

```java
class Door {
    void open() { System.out.println("Door opens"); }
}

class BankVaultDoor extends Door {
    @Override
    void open() {
        super.open();                       // superclass version
        System.out.println("Vault opens");  // extra behavior
    }
}
```

### Benefits of Inheritance

1. Code reusability
2. Method overriding
3. Establishes a logical hierarchy (Generic -> Specific)
4. Improves code organization

---

## 11. final Keyword

| Used on | Meaning |
| --- | --- |
| final variable | value assigned once (constant) |
| final method | cannot be overridden |
| final class | cannot be extended / inherited |

---

## 12. Polymorphism

Polymorphism means "many forms": the same name behaving in different ways.

### Compile-time polymorphism (method overloading)

Same name, different parameters, resolved at compile time.

```java
class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
}
```

### Runtime polymorphism (method overriding)

Subclass redefines the parent's method, resolved at runtime based on the **actual object type**.

```java
class Shape {
    void draw() { System.out.println("Drawing a shape"); }
}

class Circle extends Shape {
    @Override
    void draw() { System.out.println("Draw a circle"); }
}
```

### Upcasting

Storing a child class object in a parent class reference.

```java
Shape s = new Circle();    // Shape = reference type, Circle = actual object
s.draw();                  // prints "Draw a circle" (decided at runtime)
```

> **Extra:** Overloading vs Overriding
>
> - Overloading: same class, same name, different parameters, decided at compile time
> - Overriding: parent and child class, same signature, decided at runtime

---

## 13. Abstraction

- One of the four core pillars of OOP
- Means **hide internal implementation details, expose only what's necessary to use**
- Focus on "what" something does, not "how" it does it

**How abstraction is achieved**

1. Abstract classes -> partial abstraction (mix of abstract + concrete methods)
2. Interfaces -> full abstraction (traditionally, only method signatures)

**Why abstraction matters**

1. Simplifies usage
2. Reduces complexity
3. Improves maintainability
4. Increases security

### Abstract Class

- A class marked with the `abstract` keyword
- Cannot be initialized directly, you can't do `new AbstractClass()`
- Can only be used through inheritance, another class must extend it
- A class must be declared abstract if it contains one or more abstract methods

**What is an abstract method?**

- A method declared but not implemented, no method body
- Forces any non-abstract subclass to provide the actual implementation

```java
abstract void abstractMethod();     // no {} body
```

**Abstract classes can still have normal methods**

```java
abstract class AbstractClass {
    abstract void abstractMethod();      // abstract

    void concreteMethod() {              // has full implementation
        System.out.println("This is concrete method");
    }
}
```

**Rule for subclasses**

- Any class that extends an abstract class must implement all abstract methods
- Only if the subclass is also declared abstract, it can skip implementing them

> **Note:** Abstract classes can have static fields and static methods.

### Interface

- A completely abstract type in Java
- Defines only the structure, no implementation
- Declared using `interface` instead of `class`
- A class implements an interface using the `implements` keyword

```java
interface Shape {
    double area();         // abstract by default
    double perimeter();    // abstract by default
}
```

- A class must implement every method declared in the interface, unless the class itself is abstract

```java
class Circle implements Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}
```

- By default, all methods are abstract, just signature
- Modern Java also allows **default methods** and **static methods**
- A class can implement multiple interfaces
- **Note:** there is no multiple class inheritance

> **Extra:** Abstract class vs Interface
>
> | Abstract class | Interface |
> | --- | --- |
> | `extends` (only one) | `implements` (many allowed) |
> | can have normal methods and fields | mainly method signatures (plus default/static methods) |
> | partial abstraction | full abstraction |

---

## 14. Enums

- Special class type used to represent a **fixed set of constants**
- Like: days of week, directions or card suits

**Why it's needed**

- Without enums, people use raw values like strings or ints for fixed categories -> error prone (typos, invalid values...)

```java
enum Day {
    MON, TUE, WED, THU, FRI, SAT, SUN
}

Day today = Day.MON;
```

- Each constant is essentially a `public static final` instance of the enum type
- Enums can have fields, constructors and methods

| Method | What it does |
| --- | --- |
| `values()` | returns an array of all constants |
| `ordinal()` | returns position of constant (starts at 0) |
| `name()` | returns constant's name as string |

---

## 15. Java Generics

- Generics = **compile-time type safety** feature in Java
- Helps catch invalid type errors at compile time instead of runtime
- Mostly used with collections (List, Set, Map, etc)
- Declared using angle brackets `<>` with a type parameter

```java
List<String> names = new ArrayList<>();
```

### Generics in class declaration

You can make a whole class generic, not just collections.

```java
public class YourClass<Class1, Class2> {
    private Class1 bob1;
    private Class2 bob2;
    // ...
}
```

- `Class1`, `Class2` are placeholder type names (type parameters)
- Avoids writing separate versions of a class for each data type
- Saves time, no need to duplicate constructors / methods

> **Note:** No primitives allowed, only use their wrapper classes.

---

## 16. Try and Catch (Exceptions)

**Exceptions** -> an event that occurs when something goes wrong during program execution.

- Java throws an exception automatically whenever an error occurs while running code
- If not handled, the program crashes and stops execution

### Syntax

```java
try {
    // code that might throw an exception
} catch (ExceptionType name) {
    // code that runs only if that exception is thrown
}
```

### How it works

1. Java attempts to run everything inside `try {}`
2. If no error occurs -> catch block is skipped
3. If a specific exception is thrown -> Java immediately jumps to the matching catch block
4. Execution continues after try/catch (program doesn't crash)

### Catching any exception

```java
catch (Exception e) {
}
```

> **Extra:** Two more things you will see in interviews
>
> - `finally { }` block runs whether or not an exception happened (good for cleanup)
> - `throw` is used to throw an exception yourself, `throws` is written in a method signature to say it may throw one (like `throws IOException` in BufferedReader)

---

## 17. Functional Interface and Lambda Expressions

**Functional interface** -> an interface with exactly **one abstract method**.

**Lambda expressions** -> a short, anonymous way to implement a functional interface inline, without writing a full class.

```
(parameters) -> { statements; }
```

```java
@FunctionalInterface    // optional
interface Greeting {
    void greet(String name);
}

Greeting g = name -> System.out.println("Hello, " + name);
g.greet("Ankit");
```

---

## 18. The Four Pillars of OOP (quick recap)

> **Extra:** a one-glance summary of what you studied above.

| Pillar | One line meaning |
| --- | --- |
| Encapsulation | bundle data + methods, hide details using private fields and getters/setters |
| Inheritance | subclass reuses and extends a superclass using `extends` |
| Polymorphism | same method name, different behavior (overloading, overriding) |
| Abstraction | hide the "how", show only the "what" (abstract classes, interfaces) |

---

# Part 3: Extra Interview Points

> **Extra:** Short points often asked in Java interviews that were not in your notes.

- **this keyword:** refers to the current object. Used to separate field names from parameters (`this.x = x`) and to call another constructor (`this(0, 0)`)
- **Constructor:** same name as class, no return type, runs when `new` is used
- **Checked vs unchecked exceptions:** checked ones (like IOException) must be handled or declared with `throws`. Unchecked ones (like NullPointerException, ArrayIndexOutOfBoundsException) are not forced by the compiler
- **String vs StringBuilder vs StringBuffer:** String is immutable, StringBuilder is mutable and fast, StringBuffer is mutable and thread-safe (slower)
- **equals() and hashCode():** if two objects are equal by `equals()`, they should have the same `hashCode()`. HashMap and HashSet depend on this
- **Object class:** every class in Java extends `Object` (gives `toString()`, `equals()`, `hashCode()`)
- **Pass by value:** Java is always pass by value. For objects, the value copied is the reference
- **Method overloading vs overriding:** see section 12
- **Interface vs abstract class:** see section 13
- **static:** belongs to the class, shared by all objects