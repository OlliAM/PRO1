package Exercise10;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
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
        drawRing(pane, 100, 100);
    }

    private void drawRing(Pane pane, double x, double y) {
        Circle outer = new Circle(x, y, 25);
        outer.setStroke(Color.BLACK);
        outer.setFill(Color.GOLD);

        Circle inner = new Circle(x, y, 20);
        inner.setStroke(Color.BLACK);
        inner.setFill(Color.WHITE);

        Ellipse gem = new Ellipse(x, y-25, 12, 6);
        gem.setStroke(Color.RED);
        gem.setFill(Color.RED);

        pane.getChildren().addAll(outer, inner, gem);
    }
}
