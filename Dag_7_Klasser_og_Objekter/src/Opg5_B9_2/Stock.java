package Opg5_B9_2;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class Stock {
    private String symbol;
    private String name;
    private double previousClosingPrice;
    private double currentPrice;
    NumberFormat formatter = new DecimalFormat("#0.00");

    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    public double getChangePercent(){
        return 100 * ((currentPrice - previousClosingPrice)/previousClosingPrice);
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPreviousClosingPrice() {
        return previousClosingPrice;
    }

    public void setPreviousClosingPrice(double previousClosingPrice) {
        this.previousClosingPrice = previousClosingPrice;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    @Override
    public String toString() {
        return  "symbol='" + symbol + '\'' +
                "\nname='" + name + '\'' +
                "\npreviousClosingPrice=" + previousClosingPrice +
                "\ncurrentPrice=" + currentPrice +
                "\nchangePercent=" +getChangePercent();

    }
}
