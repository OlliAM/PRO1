package Exercise12;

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
        pane.setPrefSize(1000, 500); // may be changed
        this.drawFigure1(pane);
//      this.drawFigure2(pane);
        return pane;
    }

    // ------------------------------------------------------------------------

    private void drawFigure1(Pane pane) {
        int x = 10;
        int y = 490;
        int h = 450;
        drawTriangle(x, y, h, pane);
        drawInnerTriangles(x, y, h, 4, pane);
    }

    private void drawFigure2(Pane pane) {
        int x = 10;
        int y = 190;
        int h = 81;
        drawTriangle(x, y, h, pane);
    }

    public void drawTriangle(double x, double y, double h, Pane pane) {
        Line base = new Line(x, y, x + h*2, y);
        Line leftDiagonal = new Line(x, y, x + h, y-h);
        Line rightDiagonal = new Line(x+h, y-h, x+h*2, y);
        pane.getChildren().addAll(base,leftDiagonal,rightDiagonal);
    }

    public void drawInnerTriangles(double x, double y, double h, int count, Pane pane) {
        double height = h/3;
        boolean drawInnerTriangles = false;
        if(count > 0) {
            drawInnerTriangles = true;
        }
        drawTriangle(x, y, height, pane);
        if(drawInnerTriangles) {
            drawInnerTriangles(x, y, height, count-1, pane);
        }

        double newx = x - 2 * height + 2 * h;
        drawTriangle(newx, y, height, pane);
        if(drawInnerTriangles) {
            drawInnerTriangles(newx, y, height, count-1, pane);
        }

        newx = x + 2 * height;
        double newy = y + height - h;
        drawTriangle(newx, newy, height, pane);
        if(drawInnerTriangles) {
            drawInnerTriangles(newx, newy, height, count-1, pane);
        }
    }
}
