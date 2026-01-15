package Opgaver;

import java.util.Scanner;

public class Opg2_7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of minutes");
        int num = input.nextInt();
        int hours = num / 60;
        int days = hours / 24;
        int years = days / 365;
        System.out.println(num + " minutes is approximately " + years + " years and " + days % 365 + " days");
    }
}
