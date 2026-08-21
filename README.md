# Student Comparator & Sorting Program

A Java program that stores student objects in an `ArrayList` and demonstrates custom object comparison, comparator classes, and a manually implemented selection sort algorithm.

## Overview

This project was developed for CSC372-1 Programming II to practice working with collections, object-oriented programming, interfaces, and sorting algorithms.

The application creates a collection of student objects containing identifying information such as name, address, and roll number. It then demonstrates sorting the students using different comparison criteria.

Rather than relying on Java's built-in collection sorting methods, the project implements a custom selection sort algorithm and uses separate comparator classes to define how student objects are compared.

## Features

- Stores student objects in an `ArrayList<Student>`
- Stores student name, address, and roll number
- Sorts students alphabetically by name
- Sorts students numerically by roll number
- Uses custom comparator classes
- Implements selection sort manually
- Demonstrates object comparison
- Separates sorting logic from student data

## Project Structure

| File | Purpose |
|---|---|
| `Main.java` | Creates the student collection and runs the sorting demonstrations |
| `Student.java` | Defines the `Student` object and its attributes |
| `NameComparator.java` | Compares students by name |
| `RollNoComparator.java` | Compares students by roll number |
| `SelectionSort.java` | Contains the custom selection sort implementation |

## Technologies & Concepts

- Java
- Object-Oriented Programming
- `ArrayList`
- Generics
- Interfaces
- `Comparator`
- Custom Object Comparison
- Selection Sort
- Algorithms & Data Structures
- Encapsulation
- Git & GitHub

## How It Works

The program creates a collection of student objects and stores them in an `ArrayList`.

Each student contains:

- Roll number
- Name
- Address

The program then demonstrates two different sorting approaches.

### Sort by Name

`NameComparator.java` defines the comparison logic used to arrange students alphabetically by name.

### Sort by Roll Number

`RollNoComparator.java` defines the comparison logic used to arrange students numerically by roll number.

### Selection Sort

`SelectionSort.java` contains a manually implemented selection sort algorithm.

The sorting algorithm uses the comparator supplied to it, allowing the same sorting logic to be reused with different comparison criteria.

This demonstrates how separating the comparison logic from the sorting algorithm makes the program more flexible and reusable.

## How to Run

Compile all Java files:

```bash
javac *.java
```

Run the program:

```bash
java Main
```

The program will create the student collection and display the sorting demonstrations.

## What I Learned

This project provided hands-on experience working with Java collections, interfaces, object comparison, and sorting algorithms.

Key areas of learning included:

- Creating and managing collections of custom objects
- Working with `ArrayList`
- Using Java's `Comparator` interface
- Creating custom comparator classes
- Separating comparison logic from sorting logic
- Implementing a sorting algorithm manually
- Working with generics
- Understanding how objects can be compared using different criteria
- Organizing code into reusable classes
- Using Git and GitHub for version control

## Why Custom Sorting?

Java provides built-in collection sorting capabilities, but implementing selection sort manually provided an opportunity to understand how sorting algorithms work internally.

Using comparator classes also demonstrates how the same sorting algorithm can operate on different criteria without changing the underlying sorting implementation.

## Future Improvements

Potential future enhancements include:

- Adding additional student attributes
- Adding more sorting criteria
- Allowing users to enter student information interactively
- Adding search functionality
- Adding filtering capabilities
- Comparing the performance of selection sort with Java's built-in sorting methods
- Adding unit tests
- Expanding the application into a student management system

## Academic Context

Developed as a project for CSC372-1 Programming II

## Author

**Samantha Widell**

**Bachelor of Science in Computer Science**  
Colorado State University Online

Expected Graduation: 2028
