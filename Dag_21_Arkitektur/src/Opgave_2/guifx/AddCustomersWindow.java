package Opgave_2.guifx;

import Opgave_2.application.controller.Controller;
import Opgave_2.application.model.Company;
import Opgave_2.application.model.Customer;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.ArrayList;

public class AddCustomersWindow extends Stage {
    Company company;

    public AddCustomersWindow(String title, Company company) {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setResizable(false);

        this.company = company;

        this.setTitle(title);
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);
    }


    ListView<Customer> lvwCustomers;

    public void initContent(GridPane pane) {
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblName = new Label("Customers");
        pane.add(lblName, 0, 0);

        lvwCustomers = new ListView<>();
        pane.add(lvwCustomers,0,1);
        lvwCustomers.getItems().setAll(Controller.getCustomers());
        lvwCustomers.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        Button btnCancel = new Button("Cancel");
        pane.add(btnCancel, 0, 2);
        GridPane.setHalignment(btnCancel, HPos.RIGHT);
        btnCancel.setOnAction(event -> this.cancelAction());

        Button btnOK = new Button("OK");
        pane.add(btnOK, 0, 2);
        GridPane.setHalignment(btnOK, HPos.LEFT);
        btnOK.setOnAction(event -> this.okAction());
    }

    private void cancelAction() {
        this.hide();
    }

    private void okAction() {
        ObservableList<Customer> selectedCustomers = lvwCustomers.getSelectionModel().getSelectedItems();
        for(Customer customer : selectedCustomers) {
            company.addCustomer(customer);
        }
        this.hide();
    }
}
