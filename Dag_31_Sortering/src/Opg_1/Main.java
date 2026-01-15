package Opg_1;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] s = {"Erna", "Elly", "Laurits", "Bertha", "Christian",
                "August", "Marius", "John", "Tove", "Poul", "Torkild"};

        System.out.println(Arrays.toString(sortStrings(s)));
    }

    public static String[] sortStrings(String[] list) {
        String[] resultList = list.clone();
        for(int i = resultList.length -1 ; i >= 0; i--) {
            for(int j = 0; j < i; j++) {
                if(resultList[j].compareTo(resultList[j+1]) > 0) {
                    swap(resultList, j, j+1);
                }
            }
        }
        return resultList;
    }

    public static String[] swap(String[] list, int i, int j) {
        String iValue = list[i];
        list[i] = list[j];
        list[j] = iValue;
        return list;
    }
}
