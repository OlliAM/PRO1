package Opgaver;

import java.util.Scanner;

public class Opg2_b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast det nedre bound");
        int lower = scanner.nextInt();
        System.out.println("Indtast det øvre bound");
        int upper = scanner.nextInt();
        System.out.println(sumEvenInts(lower, upper));
    }

    public static int sumEvenInts(int lower, int upper) {
        int i = lower;
        if (i % 2 != 0) {
            i++;
        }
        int sum = 0;
        while (i <= upper) {
            sum += i;
            i += 2;
        }
        return sum;
    }
}
