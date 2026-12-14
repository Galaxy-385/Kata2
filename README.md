# Kata 3 - CSV to JSON Data Transformation

## Description

This project reads video game information from a CSV file, validates the input data, converts valid records into domain objects and generates a JSON representation of the resulting dataset.

The application is developed in Java and follows the Ports and Adapters architectural approach, separating the domain model, application interfaces and external implementations.

## Technologies

- Java 25
- Maven
- Gson 2.15.0

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── software/ulpgc/kata3/
│   │       ├── Main.java
│   │       ├── adapters/
│   │       │   ├── CsvGameReader.java
│   │       │   └── GsonJsonWriter.java
│   │       ├── domain/
│   │       │   └── model/
│   │       │       ├── Game.java
│   │       │       └── GameDataset.java
│   │       └── ports/
│   │           ├── GameReader.java
│   │           └── JsonWriter.java
│   └── resources/
│       ├── games.csv
│       └── expected-games.json
└── test/
```

## Architecture

The project separates responsibilities into three main parts.

### Domain

Contains the application's data models:

- **Game:** Represents a video game with its title, platform, release year and genre.
- **GameDataset:** Represents the complete dataset, including its source, the total number of valid games and the list of games.

### Ports

Define the interfaces that establish how the application interacts with its input and output:

- **GameReader:** Defines the contract for reading data and creating a GameDataset.
- **JsonWriter:** Defines the contract for converting a GameDataset into a JSON string.

These interfaces keep the application independent of the specific technologies used to read and write data.

### Adapters

Provide the concrete implementations of the ports:

- **CsvGameReader:** Reads the CSV file, validates its header and records, and converts valid rows into Game objects.
- **GsonJsonWriter:** Uses the Gson library to serialize the dataset into formatted JSON.

### Main

The Main class connects the reader and writer, loads the CSV resource, executes the transformation and prints the resulting JSON.

## Data Processing

The application follows these steps:

1. Loads the `games.csv` resource.
2. Reads and validates the CSV header.
3. Processes each row, checking that it contains exactly four fields.
4. Rejects rows containing empty fields or a year that cannot be parsed as an integer.
5. Converts valid rows into Game objects.
6. Creates a GameDataset with the valid records.
7. Serializes the dataset into JSON using Gson.
8. Prints the resulting JSON to the console.

Invalid rows are ignored during processing and are not included in the resulting dataset.

## Input Data

The input file is located at:

`src/main/resources/games.csv`

It contains information about six video games.

Example:

```csv
title,platform,year,genre
Minecraft,PC,2011,Sandbox
Super Mario Odyssey,Switch,2017,Platform
The Witcher 3,PC,2015,RPG
```

Each record contains four fields:

- `title`: Name of the video game.
- `platform`: Platform on which the game is available.
- `year`: Release year.
- `genre`: Video game genre.

## Expected Output

The application generates a JSON object containing:

- `source`: Name of the input file.
- `totalGames`: Number of valid records.
- `games`: List of the processed video games.

The expected JSON output is available in:

`src/main/resources/expected-games.json`

The file contains the expected result for the six records included in the CSV input.

## Requirements

- JDK 25
- Maven

Gson is automatically managed through the Maven dependency configuration.

## How to Run

1. Clone the repository:

   `git clone https://github.com/Galaxy-385/Kata3.git`

2. Open the project in IntelliJ IDEA.

3. Configure JDK 25 as the project SDK.

4. Build the project using Maven:

   `mvn clean package`

5. Run the `Main` class from IntelliJ IDEA.

The generated JSON will be displayed in the console.

## Development Iterations

The project was developed incrementally:

1. **Domain model:** Creation of the Game and GameDataset records.
2. **Ports:** Definition of the GameReader and JsonWriter interfaces.
3. **CSV adapter:** Implementation of CSV reading, validation and conversion into domain objects.
4. **JSON adapter:** Implementation of JSON serialization using Gson.
5. **Application integration:** Connection of the components through the Main class.

## Video Demonstration

[Watch the project demonstration](https://youtu.be/Kvsi4iJ1zck)
