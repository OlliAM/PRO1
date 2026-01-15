package gui;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;

public class Pane1 extends GridPane{
    public Pane1() {
        this.setPadding(new Insets(20));
        this.setHgap(20);
        this.setVgap(10);

        GridPane pane1 = new GridPane();
        initPane(pane1);
        this.add(pane1, 0, 0);
    }

    Button button;
    ListView<String> listView;

    private void initPane(GridPane pane){
        pane.setPadding(new Insets(20));
        pane.setHgap(20);
        pane.setVgap(10);

        pane.add(new Label("Label"), 0, 0);

        button = new Button("Knap");
        button.setOnAction(event -> knapOnAction());
        pane.add(button, 1, 0);

        ArrayList<String> testData = new ArrayList<>();
        testData.add("Test 1");
        testData.add("Test 2");
        testData.add("Test 3");
        testData.add("Test 4");

        listView = new ListView<>();
        listView.getItems().setAll(testData);
        pane.add(listView, 0, 1, 2, 1);
    }

    private void knapOnAction(){
        listView.setDisable(!listView.isDisabled());
    }
}
