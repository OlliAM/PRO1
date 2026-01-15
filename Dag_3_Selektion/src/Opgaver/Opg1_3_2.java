package Opgaver;

import java.util.Random;
import java.util.Scanner;

public class Opg1_3_2 {
    public static void main(String[] args) {

        Random random = new Random();
        int number1 = random.nextInt(9);
        int number2 = random.nextInt(9);
        int number3 = random.nextInt(9);

        // Create a Scanner
        Scanner input = new Scanner(System.in);

        System.out.print(
                "What is " + number1 + " * " + number2 + " * " + number3 + "? ");

        int answer = input.nextInt();
        int realAnswer = number1 * number2 * number3;

        if(answer != realAnswer) {
            while(answer != realAnswer) {
                System.out.println("Answer is wrong, please input another answer:");
                answer = input.nextInt();
            }
        }
        System.out.println(
                number1 + " * " + number2 + " * " + number3 + " = " + answer);
    }
}
