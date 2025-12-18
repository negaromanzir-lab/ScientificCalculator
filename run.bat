@echo off
echo Compiling Scientific Calculator...
javac --module-path "C:\Program Files\Java\javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml ScientificCalculator.java

if %errorlevel% equ 0 (
    echo Compilation successful! Running calculator...
    java --module-path "C:\Program Files\Java\javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml ScientificCalculator
) else (
    echo Compilation failed. Please check your JavaFX installation.
    echo Make sure JavaFX SDK is installed and the path in this script is correct.
)

pause