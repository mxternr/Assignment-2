# Assignment - 2: Vehicle Management System — Inheritance and Abstraction

A console-based **Vehicle Management System** built in Java to demonstrate core Object-Oriented Programming principles: **inheritance**, **abstraction**, **polymorphism**, **encapsulation**, **composition**, and **aggregation**.

---

## A. Project Overview

The goal of this project is to model a fleet of vehicles (`Car`, `Motorcycle`, `Truck`) and their assigned drivers (`Driver`) using a clean, extensible class hierarchy.

### OOP Principles Applied
* **Abstraction:** `Vehicle` is an `abstract` superclass that defines common state (`brand`, `year`, `driver`) and declares abstract behaviors (`startEngine()`, `stopEngine()`) without providing engine-specific implementations.
* **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`, inheriting shared fields and methods while adding their own specialized attributes.
* **Polymorphism:** All vehicles are stored in a single `Vehicle[]` array in `Main.java`. Calling `startEngine()`, `displayInfo()`, and `stopEngine()` inside a loop dynamically invokes each subclass's overridden implementation.
* **Encapsulation & Validation:** Constructors invoke their corresponding setters (`setBrand`, `setYear`, `setDoors`, `setFuelType`, `setCapacity`, `setNumAxles`, `setName`, `setLicenseNumber`) so that all input validation (null checks and positive range checks using ternary operators) runs both on object creation and on updates.
* **Composition & Aggregation:** Each `Vehicle` holds a `private Driver driver` reference (*has-a* relationship). One `Driver` (`Aibek Kasymov`) is assigned to multiple vehicles (`Harley-Davidson` and `Toyota Camry`), demonstrating aggregation.

---

## B. Class Hierarchy

```text
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver (associated with Vehicle via composition / aggregation)
```

| Class | Type | Fields | Methods |
| :--- | :--- | :--- | :--- |
| **`Vehicle`** | Abstract Superclass | `protected String brand`<br>`protected int year`<br>`private Driver driver` | `abstract startEngine()`<br>`abstract stopEngine()`<br>`displayInfo()`<br>Getters & Setters |
| **`Car`** | Subclass of `Vehicle` | `private int doors`<br>`private String fuelType` | `@Override startEngine()`<br>`@Override stopEngine()`<br>`@Override displayInfo()`<br>Getters & Setters |
| **`Motorcycle`** | Subclass of `Vehicle` | `private boolean hasSidecar` | `@Override startEngine()`<br>`@Override stopEngine()`<br>`@Override displayInfo()`<br>Getters & Setters |
| **`Truck`** | Subclass of `Vehicle` | `double capacity` *(default)*<br>`private int numAxles` | `@Override startEngine()`<br>`@Override stopEngine()`<br>`@Override displayInfo()`<br>Getters & Setters |
| **`Driver`** | Associated Class | `private String name`<br>`private String licenseNumber` | `displayDriverInfo()`<br>Getters & Setters |

### Overridden Methods & Constructor Chaining
* Each subclass constructor calls `super(brand, year)` to initialize inherited fields before validating and setting its own attributes through setters.
* `startEngine()` and `stopEngine()` are overridden in every subclass to print vehicle-specific engine messages.
* `displayInfo()` is overridden in every subclass using `super.displayInfo()` to avoid duplicating the brand/year output, followed by each vehicle's unique properties.

### Access Modifiers Used
* **`public`:** Used for constructors, getters, setters, and interface methods so `Main` and other classes can interact with objects safely.
* **`protected`:** Used in `Vehicle` for `brand` and `year` so subclasses can access them directly within the hierarchy while hiding them from unrelated external classes.
* **`default` (package-private):** Used in `Truck` for `capacity` (no modifier) so it is visible only to classes within the same package.
* **`private`:** Used for `driver` in `Vehicle` (since subclasses use `getDriver()` / `setDriver()`), subclass-specific fields (`doors`, `fuelType`, `hasSidecar`, `numAxles`), and `Driver` fields (`name`, `licenseNumber`) to enforce strict encapsulation.

---

## C. Instructions to Compile and Run

1. Navigate to the `src/` directory:
   ```bash
   cd src
   ```
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the program:
   ```bash
   java Main
   ```

---

## D. Screenshots

![Program Output](docs/screenshots/output.png)

*(Console output showing polymorphic execution of `Car`, `Motorcycle`, and `Truck` along with `Driver` assignment and aggregation.)*

---

## E. Reflection

Using inheritance significantly simplified the design by centralizing shared properties (`brand`, `year`, `driver`) and validation logic inside the abstract `Vehicle` class. Calling setters inside every constructor ensured that invalid data (such as `null` strings or negative numbers) is caught right at object creation without duplicating validation checks.

Method overriding made it easy to customize behavior for each vehicle type without complicating the main loop. By calling `v.startEngine()`, `v.displayInfo()`, and `v.stopEngine()` on a polymorphic `Vehicle[]` array, each object automatically executed its own specialized version of those methods. Designing the project also helped clarify the practical differences between Java's four access modifiers: keeping `brand` and `year` `protected`, making `driver` `private` because subclasses don't access it directly, and using `default` (package-private) access for `capacity` in `Truck`.

---

## Project Structure

```text
