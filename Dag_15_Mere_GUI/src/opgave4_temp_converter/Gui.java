package opgave4_temp_converter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.converter.IntegerStringConverter;

import java.util.function.UnaryOperator;

public class Gui extends Application {
    private TextField celsiusTxt = new TextField();
    private TextField fahrenheitTxt = new TextField();
    private TextField celsiusToFahrenheitTxt = new TextField();
    private TextField fahrenheitToCelsiusTxt = new TextField();

    public void start(Stage stage) {
        stage.setTitle("Temperature Converter");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public void initContent(GridPane pane){
        UnaryOperator<TextFormatter.Change> integerFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("-?([0-9]+)?")) {
                return change;
            }
            return null;
        };

        // show or hide grid lines
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label celsiusLabel = new Label("Temperature in Celsius");
        pane.add(celsiusLabel, 0, 0);

        pane.add(celsiusTxt, 0, 1, 1, 1);
        celsiusTxt.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 0, integerFilter));

        Label fahrenheitLabel = new Label("Temperature in Fahrenheit");
        pane.add(fahrenheitLabel, 1, 0);

        pane.add(fahrenheitTxt, 1, 1, 1, 1);
        fahrenheitTxt.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), 0, integerFilter));

        Label celsiusToFahrenheitLabel = new Label("Celsius to Fahrenheit:");
        pane.add(celsiusToFahrenheitLabel, 0, 4);

        pane.add(celsiusToFahrenheitTxt, 0, 5, 1, 1);
        celsiusToFahrenheitTxt.setEditable(false);

        Label fahrenheitToCelsius = new Label("Fahrenheit to Celsius:");
        pane.add(fahrenheitToCelsius, 1, 4);

        pane.add(fahrenheitToCelsiusTxt, 1, 5, 1, 1);
        fahrenheitToCelsiusTxt.setEditable(false);

        // add a button to the pane (at col=1, row=1)
        Button convertToFahrenheitBtn = new Button("Convert to Fahrenheit");
        pane.add(convertToFahrenheitBtn, 0, 3);
        GridPane.setMargin(convertToFahrenheitBtn, new Insets(10, 10, 0, 10));
        convertToFahrenheitBtn.setOnAction(event -> this.convertToFahrenheit());

        Button convertToCelsiusBtn = new Button("Convert to Celsius");
        pane.add(convertToCelsiusBtn, 1, 3);
        GridPane.setMargin(convertToCelsiusBtn, new Insets(10, 10, 0, 10));
        convertToCelsiusBtn.setOnAction(event -> this.convertToCelsius());
        System.out.println("her");
    }

    public void convertToFahrenheit(){
        double temp = Double.parseDouble(celsiusTxt.getText());
        celsiusToFahrenheitTxt.setText((9.0/5.0 * temp + 32) + "℉");
    }

    public void convertToCelsius() {
        double temp = Double.parseDouble(fahrenheitTxt.getText());
        fahrenheitToCelsiusTxt.setText((temp - 32) * (5.0/9.0) + "℃");
    }
}
