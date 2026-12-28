# Movie Ticket Reservation System

## Project Description

Movie Ticket Reservation System is a Java console-based application developed as part of an Object-Oriented Programming assignment.

The project manages information about films, viewers, and cinemas. It demonstrates the main principles of Object-Oriented Programming and provides basic operations for managing a collection of films.

## Technologies Used

- Java
- IntelliJ IDEA
- Git
- GitHub
- ArrayList Collections

## Project Structure

The project contains the following classes:

| Class | Description |
|---|---|
| `Person` | Abstract parent class that stores common viewer information, such as name and age. |
| `Viewer` | Represents a viewer and inherits attributes from the `Person` class. |
| `Film` | Stores film information: title, genre, duration, and rating. |
| `Cinema` | Stores cinema information: name, address, and number of halls. |
| `MovieCatalog` | Manages the film collection and provides searching, filtering, and sorting operations. |
| `Main` | The main class that creates objects and demonstrates the program's functionality. |

## Implemented Features

- Creating and displaying film, viewer, and cinema objects.
- Adding films to an `ArrayList` collection.
- Searching for films by title.
- Filtering films by genre.
- Sorting films by rating in descending order.
- Updating film ratings.
- Comparing objects using `equals()`.
- Generating object hash codes using `hashCode()`.
- Displaying object information using `toString()`.

## Object-Oriented Programming Concepts

The project demonstrates the following OOP concepts:

**1. Encapsulation**

Attributes are declared as `private`. Getters and setters are used to access and modify object data.

**2. Inheritance**

The `Viewer` class inherits from the abstract `Person` class using the `extends` keyword.

**3. Abstraction**

The `Person` class is abstract and contains an abstract `displayInfo()` method.

**4. Polymorphism**

The `Viewer` class overrides the `displayInfo()` method. Polymorphism is demonstrated by using a `Person` reference to access a `Viewer` object.

**5. Method Overriding**

The `toString()`, `equals()`, and `hashCode()` methods are overridden in the `Film`, `Viewer`, and `Cinema` classes.

## How to Run the Project

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure the Java JDK is installed.
4. Open `Main.java`.
5. Run the `main()` method.

## Example Operations

The application demonstrates:

- Searching for the film "Avatar".
- Filtering films by the "Sci-Fi" genre.
- Sorting films by their ratings.
- Comparing film objects.
- Displaying information about viewers and cinemas.

## Author

**Kulsin Seiten**
