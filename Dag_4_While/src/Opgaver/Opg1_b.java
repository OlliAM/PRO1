package Opgaver;

import java.util.Scanner;

public class Opg1_b {
    public static void main(String[] args) {
        int i = 1;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast et limit for kvadrattallene");
        int limit = scanner.nextInt();
        int sum = 0;

        while((i*i) <= limit) {
            sum += (i*i);
            i++;
        }
        System.out.println(sum);
    }
}
