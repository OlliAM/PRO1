package Opg_4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileName = "Dag_32_Fletning/src/Opg_4/tal.txt";
        System.out.println(linFileSearch(fileName, 219));
    }

    public static boolean linFileSearch(String fileName, int target) {
        boolean found = false;
        File file = new File(fileName);
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNext() && !found) {
                if(scanner.hasNextInt()) {
                    int current = scanner.nextInt();
                    if(current == target) {
                        found = true;
                    }
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println(e);
        }
        return found;
    }
}
