package Opg_2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] list1 = {2, 4, 6, 8, 10, 12, 14};
        int[] list2 = {1, 2, 4, 5, 6, 9, 12, 17};

        System.out.println(Arrays.toString(commonNumbers(list1, list2)));
    }

    /**
     * Returnerer et sorteret array der indeholder alle
     * elementer l1 og l2 har til fælles
     * Krav: l1 og l2 er sorterede, indeholder ikke dubletter og
     * indeholder ikke tomme pladser
     */
    public static int[] commonNumbers(int[] l1, int[] l2) {
        int size = Math.min(l1.length, l2.length);
        int[] result = new int[size];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i < l1.length && j < l2.length) {
            if(l1[i] < l2[j]) {
                i++;
            }
            else if(l1[i] > l2[j]){
                j++;
            }
            else {
                result[k] = l1[i];
                i++;
                j++;
                k++;
            }
        }
        return Arrays.copyOf(result,k);
    }
}
