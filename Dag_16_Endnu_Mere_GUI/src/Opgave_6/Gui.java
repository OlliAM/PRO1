package Opgave_6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Gui extends Application {

    public void start(Stage stage) {
        stage.setTitle("Gui Demo 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
    Slider redSlider = new Slider(0,255,0);
    Slider greenSlider = new Slider(0,255,0);
    Slider blueSlider = new Slider(0,255,0);


    public void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label redLabel = new Label("Red:");
        pane.add(redLabel,0,0);
        pane.add(redSlider,1,0);
        redSlider.valueProperty().addListener(event -> sliderValueChanged(pane));

        Label greenLabel = new Label("Green:");
        pane.add(greenLabel,0,1);
        pane.add(greenSlider,1,1);
        greenSlider.valueProperty().addListener(event -> sliderValueChanged(pane));

        Label blueLabel = new Label("Blue:");
        pane.add(blueLabel,0,2);
        pane.add(blueSlider,1,2);
        blueSlider.valueProperty().addListener(event -> sliderValueChanged(pane));
        pane.setStyle("-fx-background: #000000");
    }

    public void sliderValueChanged(GridPane pane) {
        int redValue = (int) redSlider.getValue();
        int greenValue = (int) greenSlider.getValue();
        int blueValue = (int) blueSlider.getValue();
        String color = "#" +
                String.format("%02x", redValue) +
                String.format("%02x", greenValue) +
                String.format("%02x", blueValue);
        pane.setStyle("-fx-background: " + color);
    }


}
