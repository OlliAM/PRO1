package Opgave_2.guifx;

import Opgave_2.application.controller.Controller;
import Opgave_2.application.model.Company;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class CreateCustomerWindow extends Stage {
    Company company;

    public CreateCustomerWindow(String title) {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);

        this.setTitle(title);
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    public CreateCustomerWindow(String title, Company company) {
        this(title);
        this.company = company;
    }

    TextField txfName;
    Label lblError;

    public void initContent(GridPane pane) {
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblName = new Label("Name");
        pane.add(lblName, 0, 0);

        txfName = new TextField();
        pane.add(txfName, 0, 1);
        txfName.setPrefWidth(200);


        Button btnCancel = new Button("Cancel");
        pane.add(btnCancel, 0, 2);
        GridPane.setHalignment(btnCancel, HPos.RIGHT);
        btnCancel.setOnAction(event -> this.cancelAction());

        Button btnOK = new Button("OK");
        pane.add(btnOK, 0, 2);
        GridPane.setHalignment(btnOK, HPos.LEFT);
        btnOK.setOnAction(event -> this.okAction());

        lblError = new Label();
        pane.add(lblError, 0, 5);
        lblError.setStyle("-fx-text-fill: red");
    }

    private void cancelAction() {
        txfName.clear();
        this.hide();
    }

    private void okAction() {
        String name = txfName.getText().strip();
        if(!name.isEmpty()) {
            Controller.createCustomer(name, company);
            txfName.clear();
            lblError.setText("");
            this.hide();
        }
        else {
            lblError.setText("Name field is empty");
        }
    }
}
