package Opgave_1;

public class App {
    public static void main(String[] args) {
        Car bitchCar = new Car(2020, "FUCK123");
        bitchCar.setPricePerDay(666.0);

        Rental fuckRental = new Rental(5, "2024-04-01");
        Rental shitRental = new Rental(10, "2024-04-10");
        Rental bitchRental = new Rental(3, "2024-04-15");

        // Add rentals to the bitchCar
        bitchCar.addRental(fuckRental);
        bitchCar.addRental(shitRental);
        bitchCar.addRental(bitchRental);

        // Check the maxRentalDays
        int maxRentalShitDays = bitchCar.maxRentalDays();
        System.out.println("Max rental days for the bitch car with license " + bitchCar.getLicense() + ": " + maxRentalShitDays);

        // Expected output: 10
    }
}
