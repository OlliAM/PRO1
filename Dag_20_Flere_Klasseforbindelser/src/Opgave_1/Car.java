package Opgave_1;

import java.util.ArrayList;

/**
 * Represents a car that can be rented.
 */
public class Car {
    private String license;
    private double pricePerDay;
    private int purchaseYear;
    private ArrayList<Rental> rentals;

    /**
     * Constructs a new Car with a given purchase year and license plate.
     * @param purchaseYear The year the car was purchased.
     * @param license The car's license plate number.
     */
    public Car(int purchaseYear, String license) {
        this.purchaseYear = purchaseYear;
        this.license = license;
        rentals = new ArrayList<>();
    }

    /**
     * Adds a rental to this car if not already present,
     * and ensures the car is also added to the rental.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            rental.addCar(this);
        }
    }

    /**
     * Removes a rental from this car,
     * and removes the car from the rental as well.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        if (rentals.contains(rental)) {
            rentals.remove(rental);
            rental.removeCar(this);
        }
    }

    /**
     * Calculates the maximum number of rental days this car has been rented.
     * @return The maximum rental duration in days.
     */
    public int maxRentalDays() {
        int maxdays = 0;
        for (Rental rental : rentals) {
            if (rental.getDays() > maxdays) {
                maxdays = rental.getDays();
            }
        }
        return maxdays;
    }

    /**
     * Sets the price per day for renting the car.
     * @param price The daily rental price.
     */
    public void setPricePerDay(double price) {
        this.pricePerDay = price;
    }

    /**
     * Gets the license plate number of the car.
     * @return The license string.
     */
    public String getLicense() {
        return license;
    }

    /**
     * Gets the daily rental price of the car.
     * @return The price per day.
     */
    public double getPricePerDay() {
        return pricePerDay;
    }

    /**
     * Gets the year the car was purchased.
     * @return The purchase year.
     */
    public int getPurchaseYear() {
        return purchaseYear;
    }
}
