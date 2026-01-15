package Opgaver;

import java.util.Arrays;

public class Opg3_og_4 {
    public static void main(String[] args) {
        int[] a = {4, 6, 7, 2, 3, 4};
        int[] b = {4, 6, 8, 2, 6, 7, 4};

        System.out.println(Arrays.toString(sumArrays(a, b)));
        System.out.println(hasUneven(b));
    }

    public static int[] sumArrays(int[] a, int[] b) {
        int[] sumArray = new int[Math.max(a.length, b.length)];
        for (int i = 0; i < sumArray.length; i++) {
            if (i >= a.length) {
                sumArray[i] = 0;
            } else sumArray[i] = a[i];
            if (i < b.length) {
                sumArray[i] += b[i];
            }
        }
        return sumArray;
    }

    public static boolean hasUneven(int[] t) {
        boolean hasUneven = false;
        for (int j : t) {
            if (j % 2 == 1) {
                hasUneven = true;
                break;
            }
        }
        return hasUneven;
    }


}
