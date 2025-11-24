# Terms & Conditions Simplifier

## Overview
A Java CLI application that ingests Terms & Conditions text files, applies rule-based simplifications and clause detection, scores risky clauses, and stores results in an H2 database.

## Features
- Upload or provide path to a `.txt` file containing T&Cs.
- Sentence-level simplification using a small rule map.
- Clause detection for common risky clause types (auto-renewal, arbitration, data sharing, liability limits).
- Stores documents and detected clause flags in an H2 database.
- Multithreaded processing pipeline using ExecutorService.

## Technologies
- Java 11
- H2 (embedded database)
- JDBC
- Maven
- JUnit

## How to build and run
1. Build:
   ```
   mvn clean package
   ```
2. Run (example):
   ```
   java -cp target/terms-simplifier-1.0-SNAPSHOT.jar com.vityarthi.terms.MainApp sample-data/sample1.txt
   ```
   If no file path is provided, the app will show usage.

## Project structure
See `src/main/java` for source files. `schema.sql` contains the DB schema used at startup.

## Testing
Run:
```
mvn test
```

