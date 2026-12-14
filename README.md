# Kata 2 — Input and Output in Java

## Project Overview

This project implements an employee data processing application in Java using `InputStream` and `OutputStream`.

The application reads employee information from different input sources, transforms the data into domain objects, calculates the number of employees by gender, and writes the results to different output destinations.

The implementation follows a modular design that separates data access, data loading, summary calculation, and output responsibilities.

## Objectives

- Read tabular data using `InputStream`.
- Write results using `OutputStream`.
- Support multiple input sources.
- Support multiple output destinations.
- Transform input rows into domain entities.
- Separate data loading, calculation, and writing responsibilities.
- Handle invalid data and input errors without unnecessarily interrupting the entire process.

## Technologies

- Java 27
- Maven
- IntelliJ IDEA
- Git and GitHub

## Project Structure

The application is located in `src/main/java/software/ulpgc/`.

```text
src/
└── main/
    └── java/
        └── software/
            └── ulpgc/
                ├── Employee.java
                ├── Gender.java
                ├── EmployeeLoader.java
                ├── TsvEmployeeLoader.java
                ├── EmployeeSource.java
                ├── FileEmployeeSource.java
                ├── UrlEmployeeSource.java
                ├── EmployeeSummary.java
                ├── EmployeeSummaryCalculator.java
                ├── EmployeeSummaryWriter.java
                └── Main.java
```

### Main Components

| Class | Responsibility |
|---|---|
| `Employee` | Represents an employee through their name and gender. |
| `Gender` | Defines the supported gender values: `Male`, `Female`, and `Unknown`. |
| `EmployeeLoader` | Defines the interface for loading employees from an `InputStream`. |
| `TsvEmployeeLoader` | Reads TSV data and converts valid rows into employee objects. |
| `EmployeeSource` | Defines the interface for opening an input source. |
| `FileEmployeeSource` | Reads employee data from a local file. |
| `UrlEmployeeSource` | Reads employee data from a URL. |
| `EmployeeSummary` | Represents the calculated employee counts. |
| `EmployeeSummaryCalculator` | Calculates the number of employees for each gender. |
| `EmployeeSummaryWriter` | Writes the calculated summary to an `OutputStream`. |
| `Main` | Coordinates the application components and selects the input source and output destination. |

## Input Format

The application expects a TSV (Tab-Separated Values) file.

- The first row contains the column headers.
- Columns are separated by tab characters.
- The employee name is read from the first column.
- The employee gender is read from the sixth column.

Empty lines are ignored.

Rows with missing required columns, empty employee names, or unsupported gender values are skipped with a warning.

If the gender field is empty, the employee is assigned the `Unknown` gender instead of being discarded.

## Compilation

A compatible JDK and Maven installation are required.

From the project root directory, execute:

```bash
mvn clean compile
```

## Execution

The application accepts two optional arguments:

1. Input source.
2. Output destination.

### Default execution

If no arguments are provided, the application reads data from the configured URL and prints the summary to the console.

```bash
java -cp target/classes software.ulpgc.Main
```

### Read from a local file

```bash
java -cp target/classes software.ulpgc.Main employees.tsv
```

### Read from a URL

```bash
java -cp target/classes software.ulpgc.Main "https://example.com/employees.tsv"
```

### Write the summary to a file

```bash
java -cp target/classes software.ulpgc.Main employees.tsv summary.txt
```

The output destination can also be the console by using `-`:

```bash
java -cp target/classes software.ulpgc.Main employees.tsv -
```

The application supports both local files and URLs as input sources, and the console and local files as output destinations.

## Example Output

```text
Male: 16
Female: 8
Unknown: 1
```

The values shown are illustrative. The actual counts depend on the input data.

## Architecture and Design

The application separates its responsibilities into different components.

### Input Source

The `EmployeeSource` interface abstracts the origin of the data.

Its implementations are:

- `FileEmployeeSource`, which opens a local file.
- `UrlEmployeeSource`, which opens a remote resource using a URI.

This allows the input source to change without modifying the loading or processing logic.

### Data Loading

The `EmployeeLoader` interface defines how employee data is loaded from an `InputStream`.

`TsvEmployeeLoader` implements this interface by reading the TSV content, extracting the required fields, and creating `Employee` objects.

Invalid rows are skipped with warnings, while employees with an empty gender field are assigned `Unknown`.

### Summary Calculation

`EmployeeSummaryCalculator` processes the list of employees and calculates the number of employees belonging to each gender.

The resulting counts are stored in an `EmployeeSummary` object.

This keeps the calculation independent of the input source and output destination.

### Output

`EmployeeSummaryWriter` receives an `EmployeeSummary` and writes its contents to an `OutputStream`.

The same writer can therefore send the results to the console or to a file without changing the calculation logic.

### Application Coordination

`Main` connects all the components:

1. Selects the input source.
2. Opens the input stream.
3. Loads the employee data.
4. Calculates the summary.
5. Selects the output destination.
6. Writes the results.

It also handles input and configuration errors by displaying understandable error messages.

## Error Handling

The application considers several possible problems:

- Missing or inaccessible local input files.
- Invalid or inaccessible URLs.
- Empty input files.
- Malformed TSV rows.
- Missing required columns.
- Empty employee names.
- Unsupported gender values.
- Empty gender fields.

Malformed rows and unsupported gender values are skipped with warnings. Empty gender fields are represented by `Unknown`, allowing the employee to remain in the summary.

Input and output streams are managed using try-with-resources in `Main`, ensuring that resources are properly closed.

## Verification

The application can be verified using the following scenarios:

- Reading employee data from a local TSV file.
- Reading employee data from a URL.
- Printing the summary to the console.
- Saving the summary to a local file.
- Processing an input file containing empty gender fields.
- Skipping malformed rows and unsupported gender values.
- Handling missing files and inaccessible URLs.
- Processing an empty input file.
- Confirming that changing the order of the input rows does not change the summary.
- Confirming that the same input data produces the same summary regardless of its source.

The current Maven configuration does not include an automated testing dependency. These scenarios can be checked by executing the application with different input files and destinations.

## Kata Repetitions

The repository contains three development branches representing the successive kata iterations:

- **Iteration 1:** Initial implementation of the employee processing application, establishing the basic domain model and input/output structure.
- **Iteration 2:** Second implementation, developed in the `iteration-2` branch, repeating the same kata scope.
- **Iteration 3:** Third implementation, developed in the `iteration-3` branch, repeating the same kata scope.

The `main` branch contains the consolidated implementation, including the separation of summary calculation from output writing and the improvements to data validation and error handling.

## Explanatory Video

**Video:** https://youtu.be/ha6qb0bAKgw

The video explains the application's architecture, the use of `InputStream` and `OutputStream`, the different input sources and output destinations, and the responsibilities of the main components.

Maximum duration: 7 minutes.

## Repository

**GitHub:** https://github.com/Galaxy-385/Kata2
