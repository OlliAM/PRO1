package Opgave_3;

public class App {
    public static void main(String[] args) {
        Car car1 = new Car(2008, "ABCDE");
        Car car2 = new Car(2025, "IMAGAMER");
        Car car3 = new Car(1965, "RUSTBUCKET");
        Car car4 = new Car(6969, "xxx");
        Car car5 = new Car(2000, "Y2K");

        car1.setPricePerDay(100);
        car2.setPricePerDay(200);
        car3.setPricePerDay(300);
        car4.setPricePerDay(400);
        car5.setPricePerDay(500);

        Rental rental1 = new Rental(10,"2025-01-01");
        rental1.addCar(car1);
        rental1.addCar(car3);
        rental1.addCar(car5);

        Rental rental2 = new Rental(3, "2025-03-19");
        rental2.addCar(car1);
        rental2.addCar(car3);
        rental2.addCar(car5);

        System.out.println("Price for rental no. " + rental1.getNumber() + ": " + rental1.getPrice());
        System.out.println("Price for rental no. " + rental2.getNumber() + ": " + rental2.getPrice());
    }
}
