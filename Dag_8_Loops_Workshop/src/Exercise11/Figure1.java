package Exercise11;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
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
        int x = 50; // center: (x,y)
        int y = 100;
        int r = 40; // radius: r
        while (x <= 150) {
            Circle circle = new Circle(x, y, r);
            circle.setStroke(Color.BLACK);
            circle.setFill(null);
            pane.getChildren().add(circle);
            drawCross(pane, x, y, r*2);
            x += 25;
        }
    }

    private void drawCross(Pane pane, double x, double y, double w) {
        double r = w/2;
        Line crossH = new Line(x-r, y, x+r, y);
        Line crossV = new Line(x, y-r, x, y+r);
        pane.getChildren().addAll(crossH, crossV);
    }
}
