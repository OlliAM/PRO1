package Opgave_3;

import java.util.ArrayList;

public class Rental {
    private static int noOfRentals = 1;
    private final int number;
    private int days;
    private String date;
    private final ArrayList<Car> cars;

    public Rental(int days, String date) {
        this.number = noOfRentals;
        this.days = days;
        this.date = date;
        cars = new ArrayList<>();
        noOfRentals++;
    }

    public int getNumber() {
        return number;
    }
    public double getPrice() {
        double totalPrice = 0;
        for(Car car : cars) {
            totalPrice += car.getPricePerDay() * days;
        }
        return totalPrice;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public ArrayList<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public void addCar(Car car) {
        if(!cars.contains(car)) {
            cars.add(car);
        }
    }
}
