package Car;

import javafx.scene.paint.Color;

public class Main {
    public static void main(String[] args) {
        Car car = new Car(Color.BLACK, 20, 2);
        Car defaultCar = new Car();

        System.out.println("defaultCar's info\n" + car);
        System.out.println(defaultCar);

        Gui.launch(Gui.class);
    }
}
