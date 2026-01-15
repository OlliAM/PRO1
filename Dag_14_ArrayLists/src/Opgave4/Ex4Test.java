package Opgave4;

import java.util.ArrayList;
import java.util.List;

public class Ex4Test {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9));
        System.out.println("Initial list: " + nums);
        System.out.println("Switch first and last: " + switchFirstLast(nums));
        System.out.println("Change evens to zero: " + evensToZero(nums));
        System.out.println("Second highest number: " + findSecondHighest(nums));
        System.out.println("Is sorted in ascending order?: " + isSortedAscending(nums));
        System.out.println("All elements are shifted to the right: " + shiftRight(nums));
        System.out.println("Contains doublets?: " + hasDoublets(nums));
    }

    public static ArrayList<Integer> switchFirstLast(ArrayList<Integer> nums) {
        if(nums.size() == 1) {
            return nums;
        }
        ArrayList<Integer> numsClone = (ArrayList<Integer>) nums.clone();
        int first = numsClone.getFirst();                                                                               //First element is saved in a variable
        numsClone.set(0, numsClone.getLast());                                                                          //Last element is placed in the front of the list
        numsClone.set(numsClone.size()-1, first);                                                                       //Last element in the list is replaced with the variable where we saved the first element
        return numsClone;
    }

    public static ArrayList<Integer> evensToZero(ArrayList<Integer> nums) {
        ArrayList<Integer> numsClone = (ArrayList<Integer>) nums.clone();
        for(int i = 0; i < numsClone.size(); i++) {
            if(numsClone.get(i) % 2 == 0) {
                numsClone.set(i, 0);                                                                                    //If the current element in the loop is even, it's replaced with 0
            }
        }
        return numsClone;
    }

    public static int findSecondHighest(ArrayList<Integer> nums) {
        if(nums.size() < 2) {
            return 0;
        }
        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;                                                                          //Highest and second highest variables are initialized to minimum integer value
        for(int num : nums) {
            if(num > highest) {
                secondHighest = highest;                                                                                //If the current number is higher than the highest, the current highest
                highest = num;                                                                                          //is saved as the second highest, and the current highest is updated to
            }                                                                                                           //be the new number
            else if(num > secondHighest) {
                secondHighest = num;                                                                                    //If the current number is lower than the highest, but higher than the second
            }                                                                                                           //highest, the second highest variable is replaced with the new number.
        }
        return secondHighest;
    }

    public static boolean isSortedAscending(ArrayList<Integer> nums) {
        int last = Integer.MIN_VALUE;                                                                                   //A variable keeping track of the previous element in the list, initialized to
        for(int num : nums) {                                                                                           //minimum integer value.
            if((num < last)) {
                return false;                                                                                           //If the current number is higher than the last, we return false
            }
            last = num;
        }
        return true;                                                                                                    //If the loop finishes without returning false, they're all in ascending order, and we return true
    }

    public static ArrayList<Integer> shiftRight(ArrayList<Integer> nums) {
        ArrayList<Integer> numsClone = (ArrayList<Integer>) nums.clone();
        numsClone.addFirst(numsClone.getLast());                                                                    //Last number in the list is copied to the front of the list, shifting all elements to the right
        numsClone.removeLast();                                                                     //Last number is removed
        return numsClone;
    }

    public static boolean hasDoublets(ArrayList<Integer> nums) {
        ArrayList<Integer> seenNums = new ArrayList<>();                                                             //A list containing the numbers we've already seen
        for(int num : nums) {
            if(seenNums.contains(num)) {
                return true;                                                                                            //If the current number has been seen before, we return true, else we add it to our seenNums list
            }
            seenNums.add(num);
        }
        return false;                                                                                                   //If the entire list is run through without returning true, it doesn't have doublets, and returns false
    }
}
