package Opgaver;

import java.util.Arrays;

public class Opg2 {
    public static void main(String[] args) {
        int[] intArray = {4, 6, 7, 2, 3};
        System.out.println("Sum of " + Arrays.toString(intArray) + " = " + sumInts(intArray));

        double[] doubleArray = {4.0, 6.0, 7.0, 2.0, 3.0};
        System.out.println("Sum of " + Arrays.toString(doubleArray) + " = " + sumDoubles(doubleArray));
    }

    public static int sumInts(int[] t) {
        int sum = 0;
        for (int i = 0; i < t.length; i++) {
            sum += t[i];
        }
        return sum;
    }

    public static double sumDoubles(double[] t) {
        double sum = 0;
        for (int i = 0; i < t.length; i++) {
            sum += t[i];
        }
        return sum;
    }
}
