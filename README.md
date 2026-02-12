# Nepali Keyboard Typing Practice

A comprehensive typing practice application for learning Nepali keyboard, built with vanilla JavaScript and Java.

## 🌟 Features

### Frontend (Vanilla JavaScript)
- **Interactive Typing Practice**: Real-time typing practice with visual feedback
- **Virtual Nepali Keyboard**: On-screen keyboard showing Nepali characters
- **Live Statistics**: Real-time WPM (Words Per Minute), accuracy, and time tracking
- **Progress Tracking**: Visual indication of correct/incorrect characters
- **Multiple Practice Texts**: Random selection of Nepali phrases for varied practice
- **Responsive Design**: Works on desktop and mobile devices

### Backend (Java)
- **Text Generation**: Generate practice texts with different difficulty levels (easy, medium, hard)
- **Statistics Calculator**: Calculate WPM, accuracy, and typing metrics
- **Console Application**: Standalone Java application for terminal-based practice

## 🚀 Quick Start

### Web Application (GitHub Pages)
Simply visit the website and start typing!

The application will:
1. Display a Nepali text to type
2. Track your typing speed and accuracy in real-time
3. Highlight the current character to type
4. Show results when completed

### Java Backend

#### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

#### Building
```bash
cd java-backend
mvn clean compile
```

#### Running
```bash
mvn exec:java -Dexec.mainClass="com.nepali.typing.NepaliTypingPracticeApp"
```

Or build a JAR:
```bash
mvn clean package
java -jar target/nepali-typing-practice-1.0.0.jar
```

## 📁 Project Structure

```
.
├── index.html              # Main HTML file
├── app.js                  # Vanilla JavaScript application
├── styles.css              # Styling
├── java-backend/           # Java backend components
│   ├── pom.xml            # Maven configuration
│   └── src/
│       └── main/java/com/nepali/typing/
│           ├── NepaliTextGenerator.java    # Text generation
│           ├── TypingStats.java            # Statistics calculation
│           └── NepaliTypingPracticeApp.java # Main application
├── CNAME                   # Domain configuration
└── README.md              # This file
```

## 🎯 How to Use

1. **Start Practice**: Click "Start Practice" or begin typing
2. **Type the Text**: Match the displayed Nepali text character by character
3. **Monitor Progress**: Watch your WPM, accuracy, and progress in real-time
4. **Complete**: Finish typing to see your final statistics
5. **Practice Again**: Click "New Text" to try a different phrase

## 🛠️ Technologies Used

- **Frontend**: 
  - Vanilla JavaScript (ES6+)
  - HTML5, CSS3
  - Google Fonts (Noto Sans Devanagari)

- **Backend**:
  - Java 11
  - Maven

## 📝 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Prem Karki

## 🙏 Acknowledgments

- Nepali language community
- React team for the awesome framework
- Contributors and testers