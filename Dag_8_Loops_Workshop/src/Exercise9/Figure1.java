package Exercise9;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Figure1 extends Application {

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
        pane.setPrefSize(200, 200); // may be changed
        this.drawShapes(pane);
        return pane;
    }

    // ------------------------------------------------------------------------

    private void drawShapes(Pane pane) {
        double x = 180;
        double yMid = 100;
        while(x >= 5) {
            Line lineUp = new Line(x, yMid, x, yMid - (x/5));
            Line lineDown = new Line(x, yMid, x, yMid + (x/2));
            pane.getChildren().addAll(lineUp, lineDown);
            x *= 0.75;
        }
    }
}
