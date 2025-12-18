# Scientific Calculator (ሳይንሳዊ ካልኩሌተር)

A beginner-friendly JavaFX scientific calculator with Ethiopian unit conversions support and calculation history.

## Features ✅

- **Basic Operations**: Addition, subtraction, multiplication, division
- **Scientific Functions**: sin, cos, tan, log, ln, sqrt, square, power
- **Memory Functions**: MC, MR, MS, M+
- **Ethiopian Unit Conversions**:
  - Length: Meter ↔ Kend ↔ Sinzer ↔ Foot
  - Weight: Kilogram ↔ Quintal ↔ Weket ↔ Pound  
  - Area: Hectare ↔ Timad ↔ Gasha ↔ Acre
- **Calculation History**: Track all calculations and conversions
- **Modern UI**: Beautiful CSS styling with gradient backgrounds

## Requirements

- Java 11 or higher
- JavaFX SDK (download from [OpenJFX](https://openjfx.io/))

## Setup Instructions

1. **Install Java**: Make sure you have Java 11+ installed
2. **Download JavaFX**: Download JavaFX SDK from https://openjfx.io/
3. **Extract JavaFX**: Extract to a folder (e.g., `C:\Program Files\Java\javafx-sdk-17.0.2\`)
4. **Update Path**: Edit `run.bat` and update the JavaFX path to match your installation

## Running the Calculator

### Option 1: Using the batch file (Windows)
```bash
run.bat
```

### Option 2: Manual compilation and execution
```bash
# Compile
javac --module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml ScientificCalculator.java

# Run
java --module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml ScientificCalculator
```

## Usage

### Basic Calculator Tab
- Use number buttons (0-9) and decimal point
- Basic operations: +, -, ×, ÷
- Memory functions: MC (clear), MR (recall), MS (store), M+ (add to memory)
- Clear functions: C (clear all), CE (clear entry), ⌫ (backspace)

### Scientific Calculator Tab
- Trigonometric functions: sin, cos, tan (in degrees)
- Logarithmic functions: log (base 10), ln (natural log)
- Other functions: √ (square root), x² (square), x^y (power)
- Constants: π (pi), e (Euler's number)

### Ethiopian Units Tab
- **Length conversions**:
  - 1 Kend = 0.5 meters
  - 1 Sinzer = 0.25 meters
- **Weight conversions**:
  - 1 Quintal = 100 kg
  - 1 Weket ≈ 30g
- **Area conversions**:
  - 1 Timad = 0.25 hectares
  - 1 Gasha = 4 hectares

## Ethiopian Units Reference

Traditional Ethiopian measurements integrated into the calculator:

- **ቀንድ (Kend)**: Traditional length unit ≈ 0.5m
- **ሲንዘር (Sinzer)**: Smaller length unit ≈ 0.25m  
- **ኩንታል (Quintal)**: Weight unit = 100kg
- **ወቀት (Weket)**: Traditional weight ≈ 30g
- **ጥማድ (Timad)**: Land area ≈ 0.25 hectares
- **ጋሻ (Gasha)**: Larger land area ≈ 4 hectares

## Troubleshooting

1. **JavaFX not found**: Make sure JavaFX SDK is downloaded and the path in `run.bat` is correct
2. **Compilation errors**: Ensure you have Java 11+ installed
3. **Module errors**: Use the exact module path and module names as shown in the examples

## File Structure

```
├── ScientificCalculator.java  # Main calculator application
├── run.bat                   # Windows batch file to compile and run
└── README.md                # This documentation
```

The entire calculator is contained in a single Java file for beginner-friendliness, with embedded CSS styling for a modern look.