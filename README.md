# Java Guides

This repository contains Java examples and learning materials organized into Maven and Gradle projects.

## Projects

- [`java`](java/README.md): Java fundamentals and general examples, compiled with Java 25.
- [`java8`](java8/README.md): examples targeting Java 8.
- [`java11`](java11/README.md): examples targeting Java 11.
- [`java14`](java14/README.md): examples targeting Java 14.
- [`java17`](java17/README.md): examples targeting Java 17.
- [`java21`](java21/README.md): examples targeting Java 21.
- [`java25`](java25/README.md): examples targeting Java 25.
- [`Java 9-17`](Java%209-17/README.md): a Gradle course covering language and API features from Java 9 through 17.

## Requirements

- JDK 25 or later
- Maven 3.6.3 or later
- Gradle is provided by the wrapper in `Java 9-17`

## Build

Build and test the Maven projects from the repository root:

```shell
mvn verify
```

Build the Java 9–17 Gradle course separately:

```shell
cd "Java 9-17"
.\gradlew.bat build
```

Each project directory contains a README with project-specific details.
