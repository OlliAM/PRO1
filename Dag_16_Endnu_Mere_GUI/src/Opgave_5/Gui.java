package Opgave_5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Arrays;

public class Gui extends Application {

    public void start(Stage stage) {
        stage.setTitle("Gui Demo 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    ArrayList<String> boyNames = new ArrayList<>();
    ArrayList<String> girlNames = new ArrayList<>();
    ListView<String> lvNames = new ListView<>();
    TextField nameTxt = new TextField();
    RadioButton boyRadio = new RadioButton("Boy");
    RadioButton girlRadio = new RadioButton("Girl");
    ToggleGroup genderToggle = new ToggleGroup();

    public void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        pane.add(boyRadio, 1, 0);
        pane.add(girlRadio, 2, 0);
        boyRadio.setToggleGroup(genderToggle);
        girlRadio.setToggleGroup(genderToggle);

        boyRadio.setOnAction(event -> changeListView());
        girlRadio.setOnAction(event -> changeListView());
        boyRadio.setSelected(true);

        Label nameListLabel = new Label("Names:");
        pane.add(nameListLabel, 0, 1);
        pane.add(lvNames, 1, 1, 4, 2);
        lvNames.setMaxHeight(250);

        Label nameLabel = new Label("Name");
        nameTxt = new TextField();
        pane.add(nameLabel, 0, 3);
        pane.add(nameTxt, 1, 3, 4, 1);

        Button addBtn = new Button("Add");
        pane.add(addBtn, 6, 3);
        addBtn.setOnAction(event -> addName());
    }

    public void addName() {
        String name = nameTxt.getText().trim();
        if (!name.isEmpty()) {
            if (boyRadio.isSelected()) {
                boyNames.add(name);
                lvNames.getItems().add(name);

            } else if (girlRadio.isSelected()) {
                girlNames.add(name);
                lvNames.getItems().add(name);
            }
        }
        nameTxt.clear();
    }

    public void changeListView() {
        if (boyRadio.isSelected()) {
            lvNames.getItems().setAll(boyNames);
        } else if (girlRadio.isSelected()) {
            lvNames.getItems().setAll(girlNames);
        }
    }
}
