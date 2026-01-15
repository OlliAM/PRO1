package Exercise3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Figure3 extends Application {

    @Override
    public void start(Stage stage) {
        Pane root = this.initContent();
        Scene scene = new Scene(root);

        stage.setTitle("Loops"); // may be changed
        stage.setScene(scene);
        stage.show();
    }

    private Pane initContent() {
        Pane pane = new Pane();
        pane.setPrefSize(500, 500); // may be changed
        this.drawShapes(pane);
        return pane;
    }

    // ------------------------------------------------------------------------

    private void drawShapes(Pane pane) {
        double x1 = 260; // start point: (x1,y1)
        double x2 = 240; // end point: (x2,y2)
        double y2 = 10;
        double height = 500;
        double noOfLines = 5;
        double growth = 20;
        double spacing = height/noOfLines;
        for (int i = 0; i < noOfLines; i++) {
            Line line = new Line(x1, y2, x2, y2);
            pane.getChildren().add(line);
            y2 += spacing;
            x1 += growth;
            x2 -= growth;
        }
    }
}
