package Exercise6;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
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
        int yPlacement = 100;
        int counter = 0;
        int arrowLength = 3;
        Line axis = new Line(3, yPlacement, 180, yPlacement);
        Line arrowUp = new Line(180, yPlacement, 173,yPlacement - arrowLength);
        Line arrowDown = new Line(180, yPlacement, 173,yPlacement + arrowLength);
        Line tick;
        pane.getChildren().addAll(axis, arrowUp, arrowDown);
        for(int i = 0; i < 11; i++) {
            int x = 10 + (i*15);
            if(i % 5 == 0) {
                tick = new Line(x, yPlacement-6, x, yPlacement+6);
                Text text = new Text(x, yPlacement+18, "" + counter);
                pane.getChildren().add(text);
                counter += 5;
            }
            else {
                tick = new Line(x, yPlacement-3, x, yPlacement+3);
            }
            pane.getChildren().add(tick);

        }

    }
}
