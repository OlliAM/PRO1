package Opgaver;

import java.util.Arrays;
import java.util.Scanner;

public class Opgave6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast længde af dit array");
        int length = scanner.nextInt();

        int[] array = new int[length];
        for (int i = 0; i < length; i++) {
            System.out.println("Indtast " + (length - i) + " flere integers");
            array[i] = scanner.nextInt();
        }

        System.out.println(Arrays.toString(replaceFirstAndLastIndex(array)));
        System.out.println(Arrays.toString(replaceEvensWithZeros(array)));
        System.out.println(returnSecondHighest(array));
        System.out.println(sortedAscending(array));
        System.out.println(Arrays.toString(shiftRight(array)));
        System.out.println(hasDoublets(array));
    }

    public static int[] replaceFirstAndLastIndex(int[] t) {
        int[] result = t.clone();
        int finalIndex = t.length -1;
        result[0] = t[finalIndex];
        result[finalIndex] = t[0];
        return result;
    }

    public static int[] replaceEvensWithZeros(int[] t) {
        int[] result = t.clone();
        for(int i = 0; i < t.length; i++) {
            if (result[i] % 2 == 0) {
                result[i] = 0;
            }
        }
        return result;
    }

    public static int returnSecondHighest(int[] t) {
        if(t.length == 1) {
            return t[0];
        }

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < t.length; i++) {
            if(t[i] > highest) {
                secondHighest = highest;
                highest = t[i];
            }
            else if(t[i] > secondHighest) {
                secondHighest = t[i];
            }
        }
        return secondHighest;
    }

    public static boolean sortedAscending(int[] t) {
        if(t.length == 1) {
            return true;
        }

        boolean ascending = true;
        for (int i = 1; i < t.length; i++) {
            if(t[i-1] > t[i]) {
                ascending = false;
                break;
            }
        }
        return ascending;
    }

    public static int[] shiftRight(int[] t) {
        if(t.length == 1) {
            return t;
        }

        int[] result = t.clone();
        result[0] = t[t.length-1];
        for (int i = 1; i < t.length; i++){
            result[i] = t[i-1];
        }
        return result;
    }

    public static boolean hasDoublets(int[] t) {
        if(t.length == 1) {
            return false;
        }
        boolean hasDoublets = false;

        for (int i = 0; i < t.length; i++){
            for (int j = i+1; j < t.length; j++) {
                if(t[i] == t[j]) {
                    hasDoublets = true;
                    String s = new String("s");
                    break;
                }
            }
        }
        return hasDoublets;
    }
}
