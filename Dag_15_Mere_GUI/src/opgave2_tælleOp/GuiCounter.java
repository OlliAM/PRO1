package opgave2_tælleOp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class GuiCounter extends Application {
    private TextField txfNumber;

    public void start(Stage stage) {
        stage.setTitle("Gui Demo 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public void initContent(GridPane pane) {
        // show or hide grid lines
        pane.setGridLinesVisible(false);

        // set padding of the pane
        pane.setPadding(new Insets(20));
        // set horizontal gap between components
        pane.setHgap(10);
        // set vertical gap between components
        pane.setVgap(10);

        Label number = new Label("Number: ");
        pane.add(number, 0, 2);

        txfNumber = new TextField();
        txfNumber.setPrefWidth(60);
        txfNumber.setEditable(false);
        txfNumber.setText("0");
        pane.add(txfNumber, 1, 2, 1, 1);


        Button btnInc = new Button("Inc");
        pane.add(btnInc, 2, 2);
        GridPane.setMargin(btnInc, new Insets(1, 1, 30, 1));
        btnInc.setOnAction(event -> increaseAction());

        Button btnDec = new Button("Dec");
        pane.add(btnDec, 2, 2);
        GridPane.setMargin(btnDec, new Insets(30, 1, 1, 1));
        btnDec.setOnAction(event -> decreaseAction());

    }

    public void increaseAction() {
        int number = Integer.parseInt(txfNumber.getText());
        number++;
        txfNumber.setText("" + number);
    }

    public void decreaseAction() {
        int number = Integer.parseInt(txfNumber.getText());
        number--;
        txfNumber.setText("" + number);
    }


}
