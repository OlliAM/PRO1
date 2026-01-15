package Opgave1_og_2;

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
    private TextField nameTxt = new TextField();
    private TextField titleTxt = new TextField();
    private CheckBox isSeniorCbox = new CheckBox("Senior");
    private Button addBtn = new Button("Add Person");
    private ArrayList<Person> people = new ArrayList<>();
    private ListView<Person> lvPeople = new ListView<>();

    public void initContent(GridPane pane){
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label nameLabel = new Label("Name:");
        pane.add(nameLabel,0,0);
        pane.add(nameTxt,1,0);

        Label titleLabel = new Label("Title:");
        pane.add(titleLabel,0,1);
        pane.add(titleTxt,1,1);

        pane.add(isSeniorCbox, 1,2);
        pane.add(addBtn,4,2);

        Label peopleLabel = new Label("People:");
        pane.add(peopleLabel,0,3);
        pane.add(lvPeople,1,3,1,2);
        lvPeople.setMaxHeight(250);

        addBtn.setOnAction(event -> addPerson());
    }

    public void addPerson() {
        String name = nameTxt.getText().trim();
        String title = titleTxt.getText().trim();
        if(!name.isEmpty() && !title.isEmpty()) {
            Person person = new Person(name, title, isSeniorCbox.isSelected());
            people.add(person);
            lvPeople.getItems().setAll(people);
        }
        else {
            Alert error = new Alert(Alert.AlertType.INFORMATION);
            if (name.isEmpty() && title.isEmpty()) {
                error.setHeaderText("Name and title are empty");
            } else if (name.isEmpty()) {
                error.setHeaderText("Name is empty");
            } else {
                error.setHeaderText("Title is empty");
            }
            error.show();
        }
    }
}
