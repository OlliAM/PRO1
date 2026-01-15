package Car;
import javafx.scene.*;
import javafx.scene.paint.Color;

public class Car {
    private Color color;
    private int doors;
    private int wheels;

    public Car(Color color, int doors, int wheels) {
        this.color = color;
        this.doors = doors;
        this.wheels = wheels;
    }

    public Car() {
        this(Color.RED, 1, 3);
    }

    public Color getColor() {
        return color;
    }

    public int getDoors() {
        return doors;
    }

    public int getWheels() {
        return wheels;
    }

    public String toString() {
        String carName = "";
        carName += "Color: " + color;
        carName += "\nNumber of doors: " + doors;
        carName += "\nNumber of wheels: " + wheels;
        return carName;
    }
}
