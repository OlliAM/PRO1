package Opgaver;

import java.util.Scanner;

public class Opg5_b_7_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.println("Indtast " + (10 - i) + " flere integers");
            array[i] = scanner.nextInt();
        }
        noOfEvensAndOdds(array);
    }

    public static void noOfEvensAndOdds(int[] t) {
        int noOfEvens = 0;
        int noOfOdds = 0;

        for (int tal : t) {
            if (tal % 2 == 0) {
                noOfEvens++;
            } else {
                noOfOdds++;
            }
        }

        System.out.println("The number of odd numbers: " + noOfOdds);
        System.out.println("The number of even numbers: " + noOfEvens);
    }
}
