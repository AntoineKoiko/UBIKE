# SULVLO

## Project description

SULVLO is a Java REST API for a bike-sharing service (GLO-4003 course project, Université Laval). It manages user accounts, passes, orders and payments, bike stations and maintenance, and bike leases and trips.

## Documentation

The description of the REST routes is provided in the file `GLO-4003 Sulvlo.postman_collection.json` located at the root
of the project.

General documentation about the project can be found in the docs/ folder.

## Setup

## Pre-requirements

Tools:

- JDK 17 or later
- Maven (see the Maven section below)
- IntelliJ IDEA (optional, recommended)
- Postman (optional, to try the REST routes with the provided collection)

Technologies used by the project:

- Java 17
- Jersey 3.1.0 (JAX-RS) running on an embedded Jetty server
- Jackson (JSON) and Bean Validation
- JUnit 5 and Mockito (tests)

## IntelliJ

Import style/intelijiCheckStyle.xml into your checkstyle settings![img.png](.github/assets/img.png)

### Maven

Install Maven and add Maven to your OS path.
SEE: https://maven.apache.org/install.html

### Compilation

From the project root, run the following command:

```
mvn clean install
```

### Execution

- MANUALLY: a jar should be created here: sulvlo/app/target/application.jar
- INTELLIJ: click "play" in SulvloApp.java

### How to use

- Go to the address "http://localhost:8080/api/{resourcePath + resourceMethodPath}"
- See the {x}Ressource.class files (example: UserResource.class) to find out which requests are handled

