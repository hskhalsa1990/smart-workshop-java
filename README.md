# Smart Workshop (Java)

A small Java OOP simulation: machines record sensor readings and the workshop raises maintenance alerts.
Limits are demo values, not engineering standards.

## 3D diagrams (360° rotation)
![Class design](classes.gif)
![Alert flow](flow.gif)

## Run (Java 17+)
    javac Sensor.java Machine.java Lathe.java Compressor.java Workshop.java
    java Workshop

## Test (Maven)
    mvn test

## CI
Move `ci.yml` to `.github/workflows/ci.yml` to enable GitHub Actions.

## Concepts
Abstraction, inheritance, polymorphism, composition, records, unit testing.

Author: Harpreet Singh
