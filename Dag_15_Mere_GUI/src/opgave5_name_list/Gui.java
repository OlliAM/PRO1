package opgave5_name_list;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class Gui extends Application {
    private TextField nameTxt;
    private TextArea nameListTxt;

    public void start(Stage stage) {
        stage.setTitle("Gui Demo 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public void initContent(GridPane pane){
        // show or hide grid lines
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label nameLabel = new Label("Name: ");
        pane.add(nameLabel, 0, 0);

        nameTxt = new TextField();
        pane.add(nameTxt, 0, 1,1,1);

        Button addBtn = new Button("Add");
        pane.add(addBtn, 0, 3);
        addBtn.setOnAction(event -> addName());
        GridPane.setMargin(addBtn, new Insets(0,0,0,80));

        nameListTxt = new TextArea();
        pane.add(nameListTxt, 0,4);
        nameListTxt.setPrefColumnCount(16);


    }

    public void addName(){
        nameListTxt.setText(nameListTxt.getText() + nameTxt.getText() + "\n");
    }
}
