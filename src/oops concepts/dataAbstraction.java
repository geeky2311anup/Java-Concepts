# Abstraction in Java

Abstraction is an important concept of **Object-Oriented Programming (OOP)**. It means hiding implementation details and showing only the essential functionality to the user.

Java supports abstraction using:
1. Abstract classes
2. Interfaces

## Example: Abstract Class

```java
abstract class Vehicle {

    // Abstract method (no implementation)
    abstract void start();

    // Concrete method (has implementation)
    void fuel() {
        System.out.println("Vehicle needs fuel");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with key");
    }
}

public class Main {
    public static void main(String[] args) {

        // Vehicle v = new Vehicle(); // Not allowed

        Car c = new Car();

        c.start();
        c.fuel();
    }
}
```

## Output

```text
Car starts with key
Vehicle needs fuel
```

## Explanation

**1. Abstract class**

- Declared using the `abstract` keyword.
- Cannot be instantiated directly.
- Can contain both abstract and normal methods.
- Can have constructors and instance variables.

**2. Abstract method**

- Declared without a method body.
- Must be implemented by a concrete child class.
- Uses the `abstract` keyword.

**3. Inheritance**

`Car extends Vehicle`, so the `Car` class inherits the `fuel()` method and provides its own implementation of `start()`.

**4. @Override**

This annotation indicates that the child class is implementing or overriding a method inherited from its parent class.

## Key Points for Interviews

- An abstract class can have zero or more abstract methods.
- If a class contains an abstract method, the class must be declared abstract.
- An abstract class can have both abstract and concrete methods.
- A concrete subclass must implement all inherited abstract methods.
- An abstract class cannot be instantiated directly, but its reference can point to a child-class object.

## Real-Life Example

Think of a vehicle:

- Every vehicle must have a `start()` operation.
- But the starting mechanism can differ.
- A car may start with a key, while another vehicle may use a button.

The parent class defines **what must happen**, while the child class defines **how it happens**.
