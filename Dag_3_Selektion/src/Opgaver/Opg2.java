package Opgaver;

import java.util.Scanner;

public class Opg2 {
    public static String sign(int num) {
        String sign;
        if(num < 0) {
            sign = "negativ";
        }
        else if(num == 0) {
            sign = "nul";
        }
        else sign = "positiv";

        return sign;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv en integer: ");
        int tal = scanner.nextInt();
        System.out.println(sign(tal));
    }
}
