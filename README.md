# Flower Class (Java lab)

**Date:** 20 February 2024  

This repository contains a small object-oriented Java exercise: a `Flower` type that models a shop item with a name, color, unit price, and quantity in stock. The class demonstrates encapsulation (private fields), a no-argument constructor, a parameterized constructor, getters and setters, and a `toString()` implementation for readable output.

A companion `FlowerDemo` class provides a `main` method so you can compile and run the project from the command line and see default construction, parameterized construction, and a mutator in action.

## Requirements

- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) **8 or newer** (includes `javac` and `java`).

Check your install:

```bash
java -version
javac -version
```

## How to run

From the project root (the folder that contains `Flower.java` and `FlowerDemo.java`):

1. **Compile**

   ```bash
   javac Flower.java FlowerDemo.java
   ```

2. **Run**

   ```bash
   java FlowerDemo
   ```

You should see several lines printed to the console showing a default `Flower`, a `Flower` created with values, and the same object after updating the quantity.

## Project layout

| File           | Description                                      |
| -------------- | ------------------------------------------------ |
| `Flower.java`  | `Flower` class (attributes, constructors, API)   |
| `FlowerDemo.java` | Entry point with `public static void main`    |
| `README.md`    | This file                                        |

## Author

Haani — 20 February 2024
