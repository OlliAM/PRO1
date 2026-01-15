package opgave6_student_info;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.util.function.UnaryOperator;

public class Gui extends Application {
    private TextArea textAreaStudent;
    private TextField nameTxt;
    private TextField ageTxt;
    private Button incButton;
    private Button resetButton;
    private CheckBox activeBox;
    private Button createButton;
    private Button updateButton;
    private Button deleteButton;
    private Student student;

    public void start(Stage stage) {
        stage.setTitle("Gui Demo 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public void initContent(GridPane pane){
        UnaryOperator<TextFormatter.Change> integerFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("([0-9]+]*)?")) {
                return change;
            }
            return null;
        };

        // show or hide grid lines
        pane.setGridLinesVisible(true);

        // set padding of the pane
        pane.setPadding(new Insets(10));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label labelStudent = new Label("Student info:");
        pane.add(labelStudent, 0, 0);

        textAreaStudent = new TextArea();
        pane.add(textAreaStudent, 0, 1, 5, 10);
        textAreaStudent.setEditable(false);

        Label nameLabel = new Label("Name:");
        pane.add(nameLabel, 0, 11);

        nameTxt = new TextField();
        pane.add(nameTxt, 1, 11, 3,1 );

        Label ageLabel = new Label("Age:");
        pane.add(ageLabel, 0, 12);

        ageTxt = new TextField();
        pane.add(ageTxt, 1, 12);
        ageTxt.setMaxWidth(100);
        ageTxt.setTextFormatter(new TextFormatter<>(new IntegerStringConverter(), null, integerFilter));

        incButton = new Button("Inc");
        pane.add(incButton, 2, 12);
        incButton.setDisable(true);
        incButton.setOnAction(event -> incAge());

        resetButton = new Button("Reset");
        pane.add(resetButton, 4, 12);
        resetButton.setDisable(true);
        resetButton.setOnAction(event -> resetAction());

        Label activeLabel = new Label("Active:");
        pane.add(activeLabel, 0, 13);

        activeBox = new CheckBox();
        pane.add(activeBox, 1, 13);

        createButton = new Button("Create");
        pane.add(createButton,1,14);
        createButton.setOnAction(event -> createStudent());

        updateButton = new Button("Update");
        pane.add(updateButton,1,14);
        GridPane.setMargin(updateButton,new Insets(0,0,0,100));
        updateButton.setDisable(true);
        updateButton.setOnAction(event ->updateStudent());

        deleteButton = new Button("Delete");
        pane.add(deleteButton,1,14);
        GridPane.setMargin(deleteButton,new Insets(0,0,0,200));
        deleteButton.setDisable(true);
        deleteButton.setOnAction(event -> deleteAction());
    }

    public void createStudent(){
        if(!nameTxt.getText().isEmpty() && !ageTxt.getText().isEmpty()) {
            String name = nameTxt.getText();
            int age = Integer.parseInt(ageTxt.getText());
            boolean isActive = activeBox.isSelected();
            student = new Student(name, age, isActive);
            String s = "Name: " + name;
            s += "\nAge: " + age;
            if (isActive) {
                s += "\nActive: Yes";
            } else {
                s += "\nActive: No";
            }
            textAreaStudent.setText(s);
            createButton.setDisable(true);
            updateButton.setDisable(false);
            incButton.setDisable(false);
            resetButton.setDisable(false);
            deleteButton.setDisable(false);
        }

    }

    public void updateStudent() {
        if(!nameTxt.getText().isEmpty() && !ageTxt.getText().isEmpty()) {
            String name = nameTxt.getText();
            int age = Integer.parseInt(ageTxt.getText());
            boolean isActive = activeBox.isSelected();
            student.setName(name);
            student.setAge(age);
            student.setActive(isActive);
            String s = "Name: " + name;
            s += "\nAge: " + age;
            if (isActive) {
                s += "\nActive: Yes";
            } else {
                s += "\nActive: No";
            }
            textAreaStudent.setText(s);
        }
    }

    public void incAge() {
        if(!ageTxt.getText().isEmpty()) {
            int age = Integer.parseInt(ageTxt.getText());
            ageTxt.setText("" + ++age);
        }
    }

    public void resetAction() {
        nameTxt.setText(student.getName());
        ageTxt.setText("" + student.getAge());
        activeBox.setSelected(student.isActive());
    }

    public void deleteAction() {
        student = null;
        textAreaStudent.setText("");
        nameTxt.setText("");
        ageTxt.setText("");
        activeBox.setSelected(false);
        createButton.setDisable(false);
        updateButton.setDisable(true);
        incButton.setDisable(true);
        resetButton.setDisable(true);
        deleteButton.setDisable(true);

    }
}
