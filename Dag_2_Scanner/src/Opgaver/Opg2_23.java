package Opgaver;

import java.util.Scanner;

public class Opg2_23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the driving distance in miles");
        double dist = input.nextDouble();
        System.out.println("Enter miles per gallon");
        double eff = input.nextDouble();
        System.out.println("Enter price per gallon");
        double ppg = input.nextDouble();

        System.out.println("The cost of driving is $" + dist / eff * ppg);
    }
}
