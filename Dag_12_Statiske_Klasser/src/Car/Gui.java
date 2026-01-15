package Car;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Gui extends Application {

    @Override
    public void start(Stage stage) {
        Pane root = this.initContent();
        Scene scene = new Scene(root);

        stage.setTitle("Car"); // may be changed
        stage.setScene(scene);
        stage.show();
    }

    private Pane initContent() {
        Pane pane = new Pane();
        pane.setPrefSize(400, 400); // may be changed
        Car car = new Car(Color.BLACK, 2, 10);
        this.drawCar(pane, car);
        return pane;
    }

    // ------------------------------------------------------------------------

    private void drawCar(Pane pane, Car car) {
        double length = Math.max(car.getWheels() * 30 , car.getDoors() * 40);
        drawFrame(pane, car, length);
        drawWheels(pane, car, length);
    }

    private void drawFrame(Pane pane, Car car, double length) {
        int height = 200;
        Rectangle rectangle = new Rectangle(10, 100, length, height);
        rectangle.setStroke(Color.BLACK);
        rectangle.setFill(Color.WHITE);
        pane.getChildren().addAll(rectangle);
    }

    private void drawWheels(Pane pane, Car car, double length) {
        double startX = 20;
        double startY = 100;
        double wheelRadius = 10;
        double wheelSpacing = length/ car.getWheels();

        for(int i = 0; i < car.getWheels(); i++) {
            Circle circle = new Circle(startX + (i * wheelSpacing), startY+200, wheelRadius);
            pane.getChildren().add(circle);
        }
    }

}
