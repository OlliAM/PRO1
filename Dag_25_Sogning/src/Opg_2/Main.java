package Opg_2;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        Random random = new Random();
        for(int i = 0; i < 10; i++) {
            nums.add(random.nextInt(100));
        }
        System.out.println(nums);
        System.out.println(firstNumberInInterval(nums, 10, 20));
    }

    public static int firstNumberInInterval(ArrayList<Integer> nums, int lower, int higher) {
        int num = -1;
        int i = 0;
        while(num == -1 && i < nums.size()) {
            int currentNum = nums.get(i);
            if(currentNum >= lower && currentNum <= higher) {
                num = currentNum;
            }
            i++;
        }
        return num;
    }
}
