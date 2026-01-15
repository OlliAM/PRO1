package Opgave_3;

public class Car {
    private String license;
    private double pricePerDay;
    private int purchaseYear;

    public Car(int purchaseYear, String license) {
        this.purchaseYear = purchaseYear;
        this.license = license;
    }

    public void setPricePerDay(double price) {
        this.pricePerDay = price;
    }

    public String getLicense() {
        return license;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public int getPurchaseYear() {
        return purchaseYear;
    }
}
