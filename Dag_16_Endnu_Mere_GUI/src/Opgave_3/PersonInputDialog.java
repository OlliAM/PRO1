package Opgave_3;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class PersonInputDialog extends Stage {

    public PersonInputDialog(String title, Stage owner) {
        this.initOwner(owner);
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(200);
        this.setResizable(false);
        this.setTitle(title);
        GridPane pane = new GridPane();
        this.initContent(pane);
        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    TextField nameTxt = new TextField();
    TextField titleTxt = new TextField();
    CheckBox isSeniorCbox = new CheckBox("Senior");
    Person person;

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label nameLabel = new Label("Name:");
        pane.add(nameLabel,0,0);
        pane.add(nameTxt,1,0);

        Label titleLabel = new Label("Title:");
        pane.add(titleLabel,0,1);
        pane.add(titleTxt,1,1);

        pane.add(isSeniorCbox, 1,2);

        Button createBtn = new Button("Create person");
        pane.add(createBtn,0,3);
        createBtn.setOnAction(event -> addPerson());

        Button cancelBtn = new Button("Cancel");
        pane.add(cancelBtn,4,3);
        cancelBtn.setOnAction(event -> cancelAction());
    }

    public void addPerson() {
        String name = nameTxt.getText().trim();
        String title = titleTxt.getText().trim();
        if(!name.isEmpty() && !title.isEmpty()) {
            person = new Person(name, title, isSeniorCbox.isSelected());
            nameTxt.clear();
            titleTxt.clear();
            PersonInputDialog.this.hide();
        }
        else {
            Alert error = new Alert(Alert.AlertType.ERROR);
            if (name.isEmpty() && title.isEmpty()) {
                error.setHeaderText("Name and title are empty");
            } else if (name.isEmpty()) {
                error.setHeaderText("Name is empty");
            } else if(title.isEmpty()) {
                error.setHeaderText("Title is empty");
            }
            error.show();
        }
    }

    public Person getPerson() {
        return person;
    }
    public void cancelAction() {
        nameTxt.clear();
        titleTxt.clear();
        person = null;
        PersonInputDialog.this.hide();
    }

}
