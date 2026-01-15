package Opgave_3;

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
        personWindow = new PersonInputDialog("Create a person", stage);
    }
    private TextField nameTxt = new TextField();
    private TextField titleTxt = new TextField();
    private CheckBox isSeniorCbox = new CheckBox("Senior");
    private Button addBtn = new Button("Add Person");
    private ArrayList<Person> people = new ArrayList<>();
    private ListView<Person> lvPeople = new ListView<>();
    private PersonInputDialog personWindow;


    public void initContent(GridPane pane){
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        pane.add(addBtn,4,0);

        Label peopleLabel = new Label("People:");
        pane.add(peopleLabel,0,0);
        pane.add(lvPeople,1,0,1,2);
        lvPeople.setMaxHeight(250);

        addBtn.setOnAction(event -> addPerson());

    }

    public void addPerson() {
        personWindow.showAndWait();

        Person person = personWindow.getPerson();
        if(person != null) {
            people.add(person);
            lvPeople.getItems().setAll(people);
        }
    }

}
