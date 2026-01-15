package Opg_1;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        Random random = new Random();
        for(int i = 0; i < 5; i++) {
            nums.add(random.nextInt(100));
        }
        System.out.println(nums);
        System.out.println(linearSearchUneven(nums));
    }

    public static boolean linearSearchUneven(ArrayList<Integer> nums) {
        boolean hasUneven = false;
        int i = 0;
        while(!hasUneven && i < nums.size()) {
            if(nums.get(i) % 2 == 1)
                hasUneven = true;
            i++;
        }
        return hasUneven;
    }
}
