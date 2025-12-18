import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

/**
 * Scientific Calculator
 * A beginner-friendly JavaFX calculator with Ethiopian unit conversions
 */
public class ScientificCalculator extends Application {
    
    private TextField display;
    private TextArea historyArea;
    private List<String> history;
    private double memory = 0;
    private String currentOperation = "";
    private double firstOperand = 0;
    private boolean startNewNumber = true;
    
    @Override
    public void start(Stage primaryStage) {
        history = new ArrayList<>();
        
        // Main container
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");
        
        // Top section with display and history
        VBox topSection = createTopSection();
        root.setTop(topSection);
        
        // Center section with calculator buttons
        VBox centerSection = createCenterSection();
        root.setCenter(centerSection);
        
        // Create scene with CSS styling
        Scene scene = new Scene(root, 600, 750);
        scene.getStylesheets().add(createCSS());
        
        primaryStage.setTitle("Scientific Calculator");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(600);
        primaryStage.setMaxWidth(600);
        primaryStage.show();
    }
    
    private VBox createTopSection() {
        VBox topSection = new VBox(10);
        topSection.setPadding(new Insets(15));
        topSection.getStyleClass().add("top-section");
        
        // Display
        display = new TextField("0");
        display.setEditable(false);
        display.getStyleClass().add("display");
        display.setAlignment(Pos.CENTER_RIGHT);
        
        // History area
        Label historyLabel = new Label("History");
        historyLabel.getStyleClass().add("history-label");
        
        historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPrefRowCount(4);
        historyArea.getStyleClass().add("history-area");
        
        Button clearHistoryBtn = new Button("Clear History");
        clearHistoryBtn.getStyleClass().add("clear-history-btn");
        clearHistoryBtn.setOnAction(e -> {
            history.clear();
            historyArea.clear();
        });
        
        topSection.getChildren().addAll(display, historyLabel, historyArea, clearHistoryBtn);
        return topSection;
    }
    
    private VBox createCenterSection() {
        VBox centerSection = new VBox(10);
        centerSection.setPadding(new Insets(15));
        
        // Tab pane for different calculator modes
        TabPane tabPane = new TabPane();
        tabPane.getStyleClass().add("tab-pane");
        
        // Basic Calculator Tab
        Tab basicTab = new Tab("Basic");
        basicTab.setClosable(false);
        basicTab.setContent(createBasicCalculator());
        
        // Scientific Calculator Tab
        Tab scientificTab = new Tab("Scientific");
        scientificTab.setClosable(false);
        scientificTab.setContent(createScientificCalculator());
        
        // Ethiopian Units Tab
        Tab unitsTab = new Tab("Ethiopian Units");
        unitsTab.setClosable(false);
        unitsTab.setContent(createEthiopianUnitsConverter());
        
        tabPane.getTabs().addAll(basicTab, scientificTab, unitsTab);
        centerSection.getChildren().add(tabPane);
        
        return centerSection;
    }
    
    private GridPane createBasicCalculator() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(15));
        grid.getStyleClass().add("calculator-grid");
        grid.setAlignment(Pos.CENTER);
        
        // Memory buttons
        Button mcBtn = createButton("MC", "memory-btn");
        Button mrBtn = createButton("MR", "memory-btn");
        Button msBtn = createButton("MS", "memory-btn");
        Button mpBtn = createButton("M+", "memory-btn");
        
        mcBtn.setOnAction(e -> memory = 0);
        mrBtn.setOnAction(e -> display.setText(String.valueOf(memory)));
        msBtn.setOnAction(e -> memory = Double.parseDouble(display.getText()));
        mpBtn.setOnAction(e -> memory += Double.parseDouble(display.getText()));
        
        // Clear buttons
        Button clearBtn = createButton("C", "clear-btn");
        Button ceBtn = createButton("CE", "clear-btn");
        Button backBtn = createButton("⌫", "clear-btn");
        
        clearBtn.setOnAction(e -> {
            display.setText("0");
            currentOperation = "";
            firstOperand = 0;
            startNewNumber = true;
        });
        ceBtn.setOnAction(e -> display.setText("0"));
        backBtn.setOnAction(e -> {
            String text = display.getText();
            if (text.length() > 1) {
                display.setText(text.substring(0, text.length() - 1));
            } else {
                display.setText("0");
            }
        });
        
        // Number buttons
        Button[] numberBtns = new Button[10];
        for (int i = 0; i <= 9; i++) {
            final int num = i;
            numberBtns[i] = createButton(String.valueOf(i), "number-btn");
            numberBtns[i].setOnAction(e -> appendNumber(String.valueOf(num)));
        }
        
        // Operation buttons
        Button addBtn = createButton("+", "operation-btn");
        Button subBtn = createButton("-", "operation-btn");
        Button mulBtn = createButton("×", "operation-btn");
        Button divBtn = createButton("÷", "operation-btn");
        Button equalsBtn = createButton("=", "equals-btn");
        Button dotBtn = createButton(".", "number-btn");
        
        addBtn.setOnAction(e -> setOperation("+"));
        subBtn.setOnAction(e -> setOperation("-"));
        mulBtn.setOnAction(e -> setOperation("*"));
        divBtn.setOnAction(e -> setOperation("/"));
        equalsBtn.setOnAction(e -> calculate());
        dotBtn.setOnAction(e -> appendNumber("."));
        
        // Layout buttons
        grid.add(mcBtn, 0, 0);
        grid.add(mrBtn, 1, 0);
        grid.add(msBtn, 2, 0);
        grid.add(mpBtn, 3, 0);
        
        grid.add(clearBtn, 0, 1);
        grid.add(ceBtn, 1, 1);
        grid.add(backBtn, 2, 1);
        grid.add(divBtn, 3, 1);
        
        grid.add(numberBtns[7], 0, 2);
        grid.add(numberBtns[8], 1, 2);
        grid.add(numberBtns[9], 2, 2);
        grid.add(mulBtn, 3, 2);
        
        grid.add(numberBtns[4], 0, 3);
        grid.add(numberBtns[5], 1, 3);
        grid.add(numberBtns[6], 2, 3);
        grid.add(subBtn, 3, 3);
        
        grid.add(numberBtns[1], 0, 4);
        grid.add(numberBtns[2], 1, 4);
        grid.add(numberBtns[3], 2, 4);
        grid.add(addBtn, 3, 4);
        
        grid.add(numberBtns[0], 0, 5);
        GridPane.setColumnSpan(numberBtns[0], 2);
        grid.add(dotBtn, 2, 5);
        grid.add(equalsBtn, 3, 5);
        
        return grid;
    }
    
    private GridPane createScientificCalculator() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(15));
        grid.getStyleClass().add("calculator-grid");
        grid.setAlignment(Pos.CENTER);
        
        // Scientific function buttons
        Button sinBtn = createButton("sin", "scientific-btn");
        Button cosBtn = createButton("cos", "scientific-btn");
        Button tanBtn = createButton("tan", "scientific-btn");
        Button logBtn = createButton("log", "scientific-btn");
        Button lnBtn = createButton("ln", "scientific-btn");
        Button sqrtBtn = createButton("√", "scientific-btn");
        Button squareBtn = createButton("x²", "scientific-btn");
        Button powerBtn = createButton("x^y", "scientific-btn");
        Button piBtn = createButton("π", "scientific-btn");
        Button eBtn = createButton("e", "scientific-btn");
        
        sinBtn.setOnAction(e -> applyFunction("sin"));
        cosBtn.setOnAction(e -> applyFunction("cos"));
        tanBtn.setOnAction(e -> applyFunction("tan"));
        logBtn.setOnAction(e -> applyFunction("log"));
        lnBtn.setOnAction(e -> applyFunction("ln"));
        sqrtBtn.setOnAction(e -> applyFunction("sqrt"));
        squareBtn.setOnAction(e -> applyFunction("square"));
        powerBtn.setOnAction(e -> setOperation("^"));
        piBtn.setOnAction(e -> display.setText(String.valueOf(Math.PI)));
        eBtn.setOnAction(e -> display.setText(String.valueOf(Math.E)));
        
        // Layout scientific buttons
        grid.add(sinBtn, 0, 0);
        grid.add(cosBtn, 1, 0);
        grid.add(tanBtn, 2, 0);
        grid.add(logBtn, 3, 0);
        
        grid.add(lnBtn, 0, 1);
        grid.add(sqrtBtn, 1, 1);
        grid.add(squareBtn, 2, 1);
        grid.add(powerBtn, 3, 1);
        
        grid.add(piBtn, 0, 2);
        grid.add(eBtn, 1, 2);
        
        return grid;
    }
    
    private VBox createEthiopianUnitsConverter() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.getStyleClass().add("units-converter");
        
        Label titleLabel = new Label("Ethiopian Unit Conversions");
        titleLabel.getStyleClass().add("units-title");
        
        // Length conversions
        VBox lengthBox = createUnitConverterSection("Length", 
            new String[]{"Meter", "Kend", "Sinzer", "Foot"},
            new double[]{1.0, 0.5, 0.25, 3.28084});
        
        // Weight conversions
        VBox weightBox = createUnitConverterSection("Weight",
            new String[]{"Kilogram", "Quintal", "Weket", "Pound"},
            new double[]{1.0, 0.01, 33.33, 2.20462});
        
        // Area conversions
        VBox areaBox = createUnitConverterSection("Area",
            new String[]{"Hectare", "Timad", "Gasha", "Acre"},
            new double[]{1.0, 4.0, 0.25, 2.47105});
        
        vbox.getChildren().addAll(titleLabel, lengthBox, weightBox, areaBox);
        return vbox;
    }
    
    private VBox createUnitConverterSection(String title, String[] units, double[] factors) {
        VBox section = new VBox(5);
        section.getStyleClass().add("unit-section");
        
        Label sectionTitle = new Label(title);
        sectionTitle.getStyleClass().add("section-title");
        
        HBox converterBox = new HBox(5);
        converterBox.setAlignment(Pos.CENTER);
        
        TextField inputField = new TextField("1");
        inputField.getStyleClass().add("unit-input");
        inputField.setPrefWidth(80);
        
        ComboBox<String> fromUnit = new ComboBox<>();
        fromUnit.getItems().addAll(units);
        fromUnit.setValue(units[0]);
        fromUnit.getStyleClass().add("unit-combo");
        fromUnit.setPrefWidth(120);
        
        Label toLabel = new Label("to");
        toLabel.getStyleClass().add("to-label");
        
        ComboBox<String> toUnit = new ComboBox<>();
        toUnit.getItems().addAll(units);
        toUnit.setValue(units[1]);
        toUnit.getStyleClass().add("unit-combo");
        toUnit.setPrefWidth(120);
        
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.getStyleClass().add("unit-result");
        resultField.setPrefWidth(80);
        
        Button convertBtn = new Button("Convert");
        convertBtn.getStyleClass().add("convert-btn");
        
        convertBtn.setOnAction(e -> {
            try {
                double input = Double.parseDouble(inputField.getText());
                int fromIndex = fromUnit.getSelectionModel().getSelectedIndex();
                int toIndex = toUnit.getSelectionModel().getSelectedIndex();
                
                // Convert to base unit first, then to target unit
                double baseValue = input / factors[fromIndex];
                double result = baseValue * factors[toIndex];
                
                resultField.setText(String.format("%.4f", result));
                
                // Add to history
                String conversion = String.format("%.2f %s = %.4f %s", 
                    input, units[fromIndex], result, units[toIndex]);
                addToHistory(conversion);
                
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });
        
        converterBox.getChildren().addAll(inputField, fromUnit, toLabel, toUnit, resultField, convertBtn);
        section.getChildren().addAll(sectionTitle, converterBox);
        
        return section;
    }
    
    private Button createButton(String text, String styleClass) {
        Button button = new Button(text);
        button.getStyleClass().add(styleClass);
        button.setPrefSize(75, 50);
        button.setMinWidth(75);
        button.setMaxWidth(75);
        return button;
    }
    
    private void appendNumber(String number) {
        if (startNewNumber) {
            display.setText(number.equals(".") ? "0." : number);
            startNewNumber = false;
        } else {
            String current = display.getText();
            if (number.equals(".") && current.contains(".")) {
                return; // Don't add multiple decimal points
            }
            display.setText(current + number);
        }
    }
    
    private void setOperation(String operation) {
        firstOperand = Double.parseDouble(display.getText());
        currentOperation = operation;
        startNewNumber = true;
    }
    
    private void calculate() {
        if (currentOperation.isEmpty()) return;
        
        try {
            double secondOperand = Double.parseDouble(display.getText());
            double result = 0;
            
            switch (currentOperation) {
                case "+":
                    result = firstOperand + secondOperand;
                    break;
                case "-":
                    result = firstOperand - secondOperand;
                    break;
                case "*":
                    result = firstOperand * secondOperand;
                    break;
                case "/":
                    if (secondOperand == 0) {
                        display.setText("Error: Division by zero");
                        return;
                    }
                    result = firstOperand / secondOperand;
                    break;
                case "^":
                    result = Math.pow(firstOperand, secondOperand);
                    break;
            }
            
            String calculation = String.format("%.2f %s %.2f = %.6f", 
                firstOperand, currentOperation, secondOperand, result);
            addToHistory(calculation);
            
            display.setText(String.valueOf(result));
            currentOperation = "";
            startNewNumber = true;
            
        } catch (Exception e) {
            display.setText("Error");
        }
    }
    
    private void applyFunction(String function) {
        try {
            double value = Double.parseDouble(display.getText());
            double result = 0;
            
            switch (function) {
                case "sin":
                    result = Math.sin(Math.toRadians(value));
                    break;
                case "cos":
                    result = Math.cos(Math.toRadians(value));
                    break;
                case "tan":
                    result = Math.tan(Math.toRadians(value));
                    break;
                case "log":
                    result = Math.log10(value);
                    break;
                case "ln":
                    result = Math.log(value);
                    break;
                case "sqrt":
                    result = Math.sqrt(value);
                    break;
                case "square":
                    result = value * value;
                    break;
            }
            
            String calculation = String.format("%s(%.2f) = %.6f", function, value, result);
            addToHistory(calculation);
            
            display.setText(String.valueOf(result));
            startNewNumber = true;
            
        } catch (Exception e) {
            display.setText("Error");
        }
    }
    
    private void addToHistory(String calculation) {
        history.add(calculation);
        historyArea.appendText(calculation + "\n");
        historyArea.setScrollTop(Double.MAX_VALUE); // Scroll to bottom
    }
    
    private String createCSS() {
        return "data:text/css," +
            ".root { " +
            "    -fx-background-color: linear-gradient(to bottom, #2c3e50, #34495e); " +
            "    -fx-font-family: 'Segoe UI', Arial, sans-serif; " +
            "} " +
            
            ".top-section { " +
            "    -fx-background-color: rgba(255, 255, 255, 0.1); " +
            "    -fx-background-radius: 10; " +
            "} " +
            
            ".display { " +
            "    -fx-font-size: 24px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-color: #ecf0f1; " +
            "    -fx-text-fill: #2c3e50; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-color: #bdc3c7; " +
            "    -fx-border-radius: 5; " +
            "    -fx-padding: 10; " +
            "} " +
            
            ".history-label { " +
            "    -fx-font-size: 14px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-text-fill: white; " +
            "} " +
            
            ".history-area { " +
            "    -fx-background-color: #ecf0f1; " +
            "    -fx-text-fill: #2c3e50; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-color: #bdc3c7; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".clear-history-btn { " +
            "    -fx-background-color: #e74c3c; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "    -fx-padding: 5 15; " +
            "} " +
            
            ".clear-history-btn:hover { " +
            "    -fx-background-color: #c0392b; " +
            "} " +
            
            ".tab-pane { " +
            "    -fx-background-color: transparent; " +
            "} " +
            
            ".tab-pane .tab { " +
            "    -fx-background-color: #34495e; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-weight: bold; " +
            "} " +
            
            ".tab-pane .tab:selected { " +
            "    -fx-background-color: #3498db; " +
            "} " +
            
            ".calculator-grid { " +
            "    -fx-background-color: rgba(255, 255, 255, 0.1); " +
            "    -fx-background-radius: 10; " +
            "} " +
            
            ".number-btn { " +
            "    -fx-background-color: #ecf0f1; " +
            "    -fx-text-fill: #2c3e50; " +
            "    -fx-font-size: 18px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-color: #bdc3c7; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".number-btn:hover { " +
            "    -fx-background-color: #d5dbdb; " +
            "} " +
            
            ".operation-btn { " +
            "    -fx-background-color: #3498db; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-size: 18px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".operation-btn:hover { " +
            "    -fx-background-color: #2980b9; " +
            "} " +
            
            ".equals-btn { " +
            "    -fx-background-color: #27ae60; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-size: 18px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".equals-btn:hover { " +
            "    -fx-background-color: #229954; " +
            "} " +
            
            ".clear-btn { " +
            "    -fx-background-color: #e74c3c; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-size: 16px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".clear-btn:hover { " +
            "    -fx-background-color: #c0392b; " +
            "} " +
            
            ".memory-btn { " +
            "    -fx-background-color: #9b59b6; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-size: 14px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".memory-btn:hover { " +
            "    -fx-background-color: #8e44ad; " +
            "} " +
            
            ".scientific-btn { " +
            "    -fx-background-color: #f39c12; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-size: 14px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "} " +
            
            ".scientific-btn:hover { " +
            "    -fx-background-color: #e67e22; " +
            "} " +
            
            ".units-converter { " +
            "    -fx-background-color: rgba(255, 255, 255, 0.1); " +
            "    -fx-background-radius: 10; " +
            "} " +
            
            ".units-title { " +
            "    -fx-font-size: 18px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-text-fill: white; " +
            "    -fx-alignment: center; " +
            "} " +
            
            ".unit-section { " +
            "    -fx-background-color: rgba(255, 255, 255, 0.05); " +
            "    -fx-background-radius: 5; " +
            "    -fx-padding: 10; " +
            "} " +
            
            ".section-title { " +
            "    -fx-font-size: 14px; " +
            "    -fx-font-weight: bold; " +
            "    -fx-text-fill: #3498db; " +
            "} " +
            
            ".unit-input, .unit-result { " +
            "    -fx-background-color: #ecf0f1; " +
            "    -fx-text-fill: #2c3e50; " +
            "    -fx-background-radius: 3; " +
            "    -fx-border-color: #bdc3c7; " +
            "    -fx-border-radius: 3; " +
            "    -fx-min-width: 80; " +
            "    -fx-max-width: 80; " +
            "} " +
            
            ".unit-combo { " +
            "    -fx-background-color: #ecf0f1; " +
            "    -fx-text-fill: #2c3e50; " +
            "    -fx-background-radius: 3; " +
            "    -fx-border-color: #bdc3c7; " +
            "    -fx-border-radius: 3; " +
            "    -fx-min-width: 120; " +
            "    -fx-max-width: 120; " +
            "} " +
            
            ".to-label { " +
            "    -fx-text-fill: white; " +
            "    -fx-font-weight: bold; " +
            "} " +
            
            ".convert-btn { " +
            "    -fx-background-color: #27ae60; " +
            "    -fx-text-fill: white; " +
            "    -fx-font-weight: bold; " +
            "    -fx-background-radius: 5; " +
            "    -fx-border-radius: 5; " +
            "    -fx-padding: 5 10; " +
            "} " +
            
            ".convert-btn:hover { " +
            "    -fx-background-color: #229954; " +
            "}";
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}