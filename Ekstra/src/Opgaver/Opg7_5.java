package Opgaver;

import java.util.Arrays;
import java.util.Scanner;

public class Opg7_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int evenCount = 0;
        int unevenCount = 0;
        int[] numbers = new int[10];

        System.out.println("Insert 10 whole numbers: ");
        // read the numbers
        for (int i = 0;  i < 10; i++) {
            numbers[i] = scanner.nextInt();

        }
        System.out.println(Arrays.toString(numbers));

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0 ){
                evenCount++;
            }
            else {
                unevenCount++;
            }

        }
        System.out.println(evenCount + " og " + unevenCount);
    }
}
