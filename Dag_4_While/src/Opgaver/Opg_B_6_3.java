package Opgaver;

import java.util.Scanner;

public class Opg_B_6_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast en integer");
        int num = scanner.nextInt();
        System.out.println(num + " baglæns er " + reverse(num));
        if(isPalindrome(num)) {
            System.out.println(num + " er et palindrom");
        }
        else {
            System.out.println(num + " er ikke et palindrom");
        }
        double d = 2.123456789;
    }

    public static int reverse(int number) {
        String rev = "";
        while (number > 0) {
            int digit = number % 10;
            rev += digit;
            number /= 10;
        }
        return Integer.parseInt(rev);
    }

    public static boolean isPalindrome(int number) {
        return number == reverse(number);
    }
}
