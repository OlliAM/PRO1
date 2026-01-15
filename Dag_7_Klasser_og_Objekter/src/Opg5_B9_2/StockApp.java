package Opg5_B9_2;

public class StockApp {
    public static void main(String[] args) {
        Stock stock1 = new Stock("Jødestjerne", "Jødernes Bank");
        stock1.setPreviousClosingPrice(10);
        stock1.setCurrentPrice(8.3);
        System.out.println(stock1);
    }
}
