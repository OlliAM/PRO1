package opgave1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GuiCombineNames extends Application {
    private TextField txfFirstName = new TextField();
    private TextField txfLastName = new TextField();
    private TextField txfFullName = new TextField();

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

        Label firstNameLable = new Label("First name: ");
        pane.add(firstNameLable, 0, 0);

        txfFirstName = new TextField();
        pane.add(txfFirstName, 0, 1, 2, 1);

        Label lastNameLable = new Label("Last name: ");
        pane.add(lastNameLable, 3, 0);

        txfLastName = new TextField();
        pane.add(txfLastName, 3, 1, 2, 1);

        Label fullNameLable = new Label("Full name: ");
        pane.add(fullNameLable, 0, 2);

        txfFullName = new TextField();
        pane.add(txfFullName, 0, 3, 6, 1);
        txfFullName.setEditable(false);

        // add a button to the pane (at col=1, row=1)
        Button btnCombine = new Button("Combine");
        pane.add(btnCombine, 3, 4);
        GridPane.setMargin(btnCombine, new Insets(10, 10, 0, 10));
        btnCombine.setOnAction(event -> this.combineButtonAction());

    }

    public void combineButtonAction(){
        String fullName = txfFirstName.getText() + " " + txfLastName.getText();
        txfFullName.setText(fullName);
    }
}
