package Opg_3;

import java.util.ArrayList;
import java.util.Arrays;

public class Opg_3 {
    public static void main(String[] args) {
        ArrayList<Integer> array1 = new ArrayList<>(Arrays.asList(7,9,13,13,13,9,7));
        ArrayList<Integer> array2 = new ArrayList<>(Arrays.asList(7,9,13,7,9,13));

        System.out.println(sameNumberAdjacent(array1));
        System.out.println(sameNumberAdjacent(array2));

        System.out.println(sameNumberMultipleAdjacent(array1,3));
        System.out.println(sameNumberMultipleAdjacent(array1, 4));
    }

    public static boolean sameNumberAdjacent(ArrayList<Integer> nums) {
        boolean sameNumberAdjacent = false;
        int i = 1;
        while(!sameNumberAdjacent && i < nums.size()) {
            int lastNum = nums.get(i-1);
            int currentNum = nums.get(i);
            if(lastNum == currentNum)
                sameNumberAdjacent = true;
            i++;
        }
        return sameNumberAdjacent;
    }

    public static boolean sameNumberMultipleAdjacent(ArrayList<Integer> nums, int targetAdjacents) {
        if(nums.size() < targetAdjacents)
            return false;

        int i = 1;
        int adjacentCount = 1;
        while(adjacentCount < targetAdjacents && i < nums.size()) {
            int lastNum = nums.get(i-1);
            int currentNum = nums.get(i);
            if(lastNum == currentNum)
                adjacentCount++;
            else
                adjacentCount = 1;
            i++;
        }
        return adjacentCount == targetAdjacents;
    }
}
