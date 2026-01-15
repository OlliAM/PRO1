package Opgave2;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Ex2 {

    public static void main(String[] args) {
        ArrayList<Integer> ints = new ArrayList<>();
        ints.add(12);
        ints.add(0);
        ints.add(45);
        ints.add(7);
        ints.add(-16);
        ints.add(0);
        ints.add(23);
        ints.add(-10);
//        ints.addAll(List.of(12, 0, 45, 7, -16, 0, 23, -10));
        System.out.println("ints: " + ints);
        System.out.println();

        // Test of sum1() method: correct sum is 61.
        int total = sum1(ints);
        System.out.println("Sum: " + total);

        // Test of sum() method: correct sum is 61.
        System.out.println("Sum: " + sum(ints));

        // Test of minimum() method: correct minimum is -16.
        System.out.println("Min: " + minimum(ints));

        // Test of maximum() method: correct maximum is 45.
        System.out.println("Max: " + maximum(ints));

        // Test of average() method: correct average is 7.625.
        System.out.println("Avg: " + average(ints));

        // Test of zeroes() method: correct number of zeroes is 2.
        System.out.println("No. of zeroes: " + zeroes(ints));

        // Test of evens() method: correct result is [12, 0, -16, 0, -10].
        System.out.println("Evens: " + evens(ints));
    }

    // sum made with for statement
    public static int sum1(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            int number = list.get(i);
            sum += number;
        }
        return sum;
    }

    /**
     * Return the sum of all numbers in the list.
     * Return 0, if the list is empty.
     */
    public static int sum(ArrayList<Integer> list) {
        int sum = 0;
        if (!list.isEmpty()) {
            for (int num : list) {
                sum += num;
            }
        }
        return sum;
    }

    /**
     * Return the minimum of all numbers in the list.
     * Pre: The list is not empty.
     */
    public static int minimum(ArrayList<Integer> list) {
        int min = Integer.MAX_VALUE;
        if (!list.isEmpty()) {
            for (int num : list) {
                if (num < min) {
                    min = num;
                }
            }
        }
        return min;
    }

    /**
     * Return the maximum of all numbers in the list.
     * Pre: The list is not empty.
     */
    public static int maximum(ArrayList<Integer> list) {
        int max = Integer.MIN_VALUE;
        if (!list.isEmpty()) {
            for (int num : list) {
                if (num > max) {
                    max = num;
                }
            }
        }
        return max;
    }

    /**
     * Return the average of the numbers in the list.
     * Pre: The list is not empty.
     */
    public static double average(ArrayList<Integer> list) {
        double average = 0;
        if (!list.isEmpty()) {
            double sum = sum(list);
            average = (double) sum / list.size();
        }
        return average;
    }

    /**
     * Return the number of zeros in the list.
     */
    public static int zeroes(ArrayList<Integer> list) {
        int noOfZeroes = 0;
        if (!list.isEmpty()) {
            for (int num : list) {
                if (num == 0) {
                    noOfZeroes++;
                }
            }
        }
        return noOfZeroes;
    }

    /**
     * Return a new list containing the even numbers in the list.
     */
    public static ArrayList<Integer> evens(ArrayList<Integer> list) {
        ArrayList<Integer> evens = new ArrayList<>();

        if(!list.isEmpty()) {
            for (int num : list) {
                if (num % 2 == 0) {
                    evens.add(num);
                }
            }
        }
        return evens;
    }
}
