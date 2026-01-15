package Opgaver;

import java.util.Arrays;
import java.util.Scanner;

public class Opg5_b_7_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[50];
        System.out.println("Indtast højst 50 integers fra 1 til 49. Afslut med 0");
        int i = 0;
        boolean running = true;
        while (running) {
            array[i] = scanner.nextInt();
            while(array[i] < 0 || array[i] > 49) {
                System.out.println("Tallet er ikke i intervallet 1 til 49. Indtast et nyt");
                array[i] = scanner.nextInt();
            }
            if(array[i] == 0) {
                running = false;
            }
            i++;
        }
        noOfOccurences(array);
    }

    public static void noOfOccurences(int[] t) {
        System.out.println(Arrays.toString(t));
        for(int i = 1; i < 50; i++) {
            int count = 0;
            for(int j = 0; j < t.length; j++) {
                if(t[j] == i) {
                    count++;
                }
            }
            if(count == 1) {
                System.out.println(i + " occurs 1 time");
            }
            else if(count > 1) {
                System.out.println(i + " occurs " + count + " times");
            }
        }
    }
}
