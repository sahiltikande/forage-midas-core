# midas-core (sample)

This is a **sample** Spring Boot project that demonstrates the Task Three integration:
- H2 in-memory database
- Spring Data JPA
- Transaction recording with atomic balance updates
- A sample `TaskThreeTests` that seeds users and prints `WALDORF_BAL=...`

## How to run

### Requirements
- Java 17
- Maven installed (`mvn -v` should work)

### Commands
```
mvn -U -Dtest=TaskThreeTests test
```

You should see a line in the test output like:
```
WALDORF_BAL=879.00
```

Round **down** to submit an integer if needed (879).
