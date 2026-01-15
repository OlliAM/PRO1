package Opgaver;

import java.util.Scanner;

public class Opg_B_6_11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast en salgsmængde");
        double salesAmount = scanner.nextDouble();
        double currentAmount = 0;
        double commission;
        System.out.println("Sales amount                       Commission");
        while(currentAmount < salesAmount) {
            commission = computeCommission(currentAmount);
            System.out.println(currentAmount + "                         " + commission);
            currentAmount += 5000;
        }
        commission = computeCommission(salesAmount);
        System.out.println(salesAmount + "                         " + commission);
    }

    public static double computeCommission(double salesAmount) {
        double commission = 0;
        if(salesAmount > 5000) {
            commission += 5000 * 0.08;
            if (salesAmount >= 10000) {
                commission += 5000 * 0.1;
                commission += (salesAmount - 10000) * 0.12;
            }
            else {
                commission += salesAmount * 0.08;
            }
        }
        else {
            commission += salesAmount * 0.06;
        }
        return commission;
    }
}
