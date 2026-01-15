package Opgave_1;

import java.util.ArrayList;

/**
 * Represents a rental involving one or more cars.
 */
public class Rental {
    private static int noOfRentals = 1;
    private final int number;
    private int days;
    private String date;
    private final ArrayList<Car> cars;

    /**
     * Constructs a rental with a number of days and a date.
     * Automatically assigns a unique rental number.
     * @param days The number of rental days.
     * @param date The date of the rental.
     */
    public Rental(int days, String date) {
        this.number = noOfRentals;
        this.days = days;
        this.date = date;
        cars = new ArrayList<>();
        noOfRentals++;
    }

    /**
     * Gets the unique number of the rental.
     * @return The rental number.
     */
    public int getNumber() {
        return number;
    }

    /**
     * Calculates the total price for all rented cars over the rental period.
     * @return The total price of the rental.
     */
    public double getPrice() {
        double totalPrice = 0;
        for (Car car : cars) {
            totalPrice += car.getPricePerDay() * days;
        }
        return totalPrice;
    }

    /**
     * Gets the number of days this rental lasts.
     * @return The number of days.
     */
    public int getDays() {
        return days;
    }

    /**
     * Sets the number of days for this rental.
     * @param days The new number of days.
     */
    public void setDays(int days) {
        this.days = days;
    }

    /**
     * Returns a list of all cars included in this rental.
     * @return A list of cars.
     */
    public ArrayList<Car> getCars() {
        return new ArrayList<>(cars);
    }

    /**
     * Adds a car to this rental if it's not already included.
     * Also ensures the rental is added to the car.
     * @param car The car to add.
     */
    public void addCar(Car car) {
        if (!cars.contains(car)) {
            cars.add(car);
            car.addRental(this);
        }
    }

    /**
     * Removes a car from this rental,
     * and ensures the rental is removed from the car as well.
     * @param car The car to remove.
     */
    public void removeCar(Car car) {
        if (cars.contains(car)) {
            cars.remove(car);
            car.removeRental(this);
        }
    }
}
