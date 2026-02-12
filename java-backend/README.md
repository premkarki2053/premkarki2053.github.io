# Nepali Typing Practice - Java Backend

This is the Java backend component of the Nepali Keyboard Typing Practice application.

## Overview

The Java backend provides utilities and logic for:
- Generating practice texts with different difficulty levels
- Calculating typing statistics (WPM, accuracy, time)
- Running a console-based typing practice application

## Components

### NepaliTextGenerator
Generates practice texts for typing practice with three difficulty levels:
- **Easy**: Short, simple words and phrases
- **Medium**: Common sentences (default)
- **Hard**: Complex sentences with various Nepali characters

### TypingStats
Calculates and manages typing statistics:
- Words Per Minute (WPM)
- Accuracy percentage
- Time elapsed
- Correct/incorrect character counts

### NepaliTypingPracticeApp
Console-based application that demonstrates the functionality:
- Interactive typing practice
- Real-time feedback
- Statistics reporting

## Building and Running

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Compile
```bash
mvn clean compile
```

### Run Console Application
```bash
mvn exec:java -Dexec.mainClass="com.nepali.typing.NepaliTypingPracticeApp"
```

### Build JAR
```bash
mvn clean package
java -jar target/nepali-typing-practice-1.0.0.jar
```

## Usage Example

```java
// Generate a practice text
String text = NepaliTextGenerator.getRandomText("medium");

// Initialize statistics
TypingStats stats = new TypingStats();
stats.startTimer();

// ... user types ...

stats.stopTimer();
stats.calculateStats(targetText, userInput);

// Get results
double wpm = stats.getWPM();
double accuracy = stats.getAccuracy();
String report = stats.getReport();
```

## API Reference

### NepaliTextGenerator

```java
// Get random text by difficulty
String text = NepaliTextGenerator.getRandomText("easy");
String text = NepaliTextGenerator.getRandomText("medium");
String text = NepaliTextGenerator.getRandomText("hard");

// Get all texts for a level
List<String> texts = NepaliTextGenerator.getAllTexts("medium");

// Get custom combined text
String customText = NepaliTextGenerator.getCustomText(3, "hard");
```

### TypingStats

```java
TypingStats stats = new TypingStats();

// Start/stop timing
stats.startTimer();
stats.stopTimer();

// Calculate statistics
stats.calculateStats(targetText, userInput);

// Get metrics
double wpm = stats.getWPM();
double accuracy = stats.getAccuracy();
double time = stats.getTimeInSeconds();
int correct = stats.getCorrectCharacters();
int incorrect = stats.getIncorrectCharacters();

// Get formatted report
String report = stats.getReport();

// Reset for new session
stats.reset();
```

## Features

- **Unicode Support**: Full support for Nepali Devanagari script
- **Accurate Metrics**: Precise WPM and accuracy calculations
- **Extensible**: Easy to add new practice texts or features
- **Standalone**: No external dependencies required

## License

Open source and available for educational purposes.
