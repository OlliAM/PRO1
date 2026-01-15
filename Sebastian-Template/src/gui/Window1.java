package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Window1 extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Semesterprøve template");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);

        Pane1 pane1 = new Pane1();
        pane.add(pane1, 0, 0);

        pane.add(new Label("Window 1"), 0, 1);

    }
}
