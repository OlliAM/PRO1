package Opgave_3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Opgave3 {
    public static void main(String[] args) {
        try {
            String fileName = "C:\\Users\\olli9\\Skrivebord\\Datamatiker\\Sem1\\Pro1\\Projekter\\Pro1\\Dag_22_Exceptions_Og_Filer\\src\\tal.txt";
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);
            ArrayList<Integer> nums = new ArrayList<>();
            while (scanner.hasNextLine()) {
                //Tilføjer til nums hvis linjen er en int, ellers springer den videre til næste linje
                try {
                    nums.add(scanner.nextInt());
                } catch (InputMismatchException e) {
                    scanner.nextLine();
                }
            }
            scanner.close();
            for (int i = nums.size() - 1; i >= 0; i--) {
                System.out.println(nums.get(i));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Der er ingen fil, idiot");
        }
    }
}
