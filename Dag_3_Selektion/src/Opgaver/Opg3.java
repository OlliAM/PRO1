package Opgaver;

import java.util.Scanner;

public class Opg3 {
    public static String inOrder(int num1, int num2, int num3) {
        String string = "Hverken eller";
        if(num1 < num2) {
            if(num2 < num3) {
                string = "Voksende";
            }
        }
        else if(num1 > num2) {
            if(num2 > num3) {
                string = "Aftagende";
            }
        }
        return string;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast 3 integers");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();
        System.out.println(inOrder(num1, num2, num3));
    }
}
