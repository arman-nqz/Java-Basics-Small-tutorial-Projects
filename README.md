# Java Basics - Small Tutorial Projects

This repository is a collection of small Java projects and practice exercises I created while learning core Java concepts, JavaFX, object-oriented programming, collections, file handling, and debugging.

Most of the work here comes from a mix of learning resources, including W3Schools, Udemy tutorials, Codecademy, and my university programming classes. The projects are intentionally small and focused, so each folder usually demonstrates one concept or one short practice task.

## What This Repository Covers

The projects in this repo cover the following Java topics:

- Java basics: variables, control flow, loops, arrays, and methods
- Object-oriented programming: classes, objects, constructors, inheritance, superclass usage, interfaces, composition, polymorphism, and method overloading
- Collections: `ArrayList`, `HashSet`, `HashMap`, sorting with `Comparable` and `Comparator`
- Java language features: enums, annotations, generics, autoboxing, inner classes, `toString()`, and `StringBuilder`
- File handling and I/O: reading from files, writing data, and searching patterns in strings or files
- Error handling and debugging: exception handling, debugging exercises, and small calculator-style practice
- JavaFX: basic GUI windows, FXML, controllers, text fields, scene builder experiments, lifecycle practice, login screens, and small interactive apps
- University coursework: lecture PDFs, lab files, and exam notes stored in the `Moodle` folder

## Folder Overview

| Folder | Main idea |
| --- | --- |
| `Annotations` | Practice with Java annotations and class behavior |
| `Arraylists`, `JavaArrayLists`, `ArrylistPolymorphism` | Array lists, collection practice, polymorphism with lists, and hash maps |
| `autoBoxing` | Wrapper classes and autoboxing |
| `Classes` | Basic class and object examples |
| `Composition` | Composition between objects |
| `Debugging` | Debugging practice with simple Java code |
| `Enums` | Enum basics |
| `ErrorHandlingProject` | Exception and error handling practice |
| `genericClasses` | Generic classes and reusable typed structures |
| `IfWhileForLoops` | Conditional statements and loop practice |
| `InterfaceClasses` | Interfaces, inheritance-style structure, and polymorphism |
| `IO Classes`, `ReadFromFile` | Reading text and number data from files |
| `JavaArrays` | Array basics |
| `OuterAndInnerClasses` | Inner class examples |
| `PatternsInStrings`, `PatternsInAStringInAFile` | Searching and matching patterns in strings and files |
| `polymorphismOverloadingMethods` | Polymorphism and method overloading examples |
| `SetsAndHshSets` | Set and hash set practice |
| `Sorting with comparable and comprator` | Sorting objects with `Comparable` and `Comparator` |
| `StringBuilderClass` | Using `StringBuilder` |
| `SuperClass` | Superclass practice |
| `ToString` | Overriding and using `toString()` |
| `HalloJavaFx`, `LifeCycleJavaFx`, `SalamJavaFx`, `sceneBuilderTest`, `TextFieldRecap`, `Javafx learn`, `Login`, `RotatingShit` | JavaFX and FXML GUI practice projects |
| `Moodle` | University class materials, lecture notes, labs, and exam notes |

## JavaFX Projects

Several folders are JavaFX projects generated with Maven and FXML structure. These include experiments with:

- JavaFX application startup and lifecycle
- FXML views and controllers
- Scene Builder layouts
- Text fields and form input
- Login and sign-up screens
- Simple interactive UI components

These projects are learning exercises, so some are rough drafts or experiments rather than finished applications.

## How to Run

Many of the smaller projects are plain Java projects created in IntelliJ IDEA. To run them:

1. Open the repository in IntelliJ IDEA or another Java IDE.
2. Find a folder with a `src/Main.java` file.
3. Run the `Main` class for that project.

For Maven-based JavaFX projects:

1. Open the specific project folder that contains a `pom.xml`.
2. Run the project from the IDE, or use Maven from that project directory:

```bash
./mvnw javafx:run
```

On Windows PowerShell, use:

```powershell
.\mvnw.cmd javafx:run
```

## Notes

- This repository is mainly for learning and practice.
- Some folder names contain typos because they were created during quick experiments while learning.
- The projects are not all connected to each other; each folder usually focuses on a separate concept.
- Some JavaFX projects include generated Maven wrapper files, FXML files, and image assets.

## Learning Sources

These exercises were inspired by and built while following:

- W3Schools Java tutorials
- Udemy Java courses
- Codecademy Java lessons
- University programming lectures, labs, and assignments

## License

This repository is licensed under the terms included in the `LICENSE` file.
