package Opgaver;

import java.util.Scanner;

public class Opg2_c {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast en integer");
        int num = scanner.nextInt();
        System.out.println("Sum of odd digits in " + num + " is ");
        System.out.print(sumOddNumbers(num));
    }

    public static int sumOddNumbers(int number) {
        int sum = 0;
        String oddNums = "";
        while(number > 0) {
            int digit = number % 10;
            if(digit % 2 != 0) {
                oddNums += digit + " + ";
                sum += digit;
            }
            number = number / 10;
        }
        if (!oddNums.isEmpty()) {
            System.out.print(oddNums.substring(0, oddNums.length() -2) + " = ");
        }
        return sum;
    }
}
