package Opgaver;

import java.util.Scanner;

public class Opg2_6 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Input an integer between 0 and 1000");
        int num = input.nextInt();
        while(num > 1000 || num < 0) {
            System.out.println("Number is not between 0 and 1000. Try again");
            num = input.nextInt();
        }
        int sum = 0;
        int numTempt = num;
        while(String.valueOf(numTempt).length() > 1) {
            sum += numTempt % 10;
            numTempt = numTempt / 10;
        }
        sum = sum + numTempt;
        System.out.println("Sum of digits in " + num + ": " + sum);
        int j = 0;
        int k = 0;
        System.out.println("j is " + j + " and " +
                "k is " + k);

    }
}
