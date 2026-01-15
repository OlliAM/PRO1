package Exercise1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Gui extends Application {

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
        //Draw an arrowhead at (100, 75)
        int x = 100;
        int y = 75;
        int lengthx = 20;
        int lengthy = 8;
        makeArrow(x, y, 1, pane);

        x = 100;
        y = 125;
        Line line3 = new Line(x, y, x + lengthx, y - lengthy);
        Line line4 = new Line(x, y, x+ lengthx, y + lengthy);

        x = 20;
        y = 50;
        Line line5 = new Line(x, y, x + lengthx, y - lengthy);
        Line line6 = new Line(x, y, x+ lengthx, y + lengthy);
        pane.getChildren().addAll(line3, line4, line5, line6);
    }

    private void makeArrow(int x, int y, int sizeFactor, Pane pane) {
        Line line1 = new Line(x, y, sizeFactor * (x + 20), sizeFactor * (y + 8));
        Line line2 = new Line(x, y, sizeFactor * (x + 20), sizeFactor * (y - 8));
        pane.getChildren().addAll(line1, line2);
    }
}
