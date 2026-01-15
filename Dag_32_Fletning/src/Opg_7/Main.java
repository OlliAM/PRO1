package Opg_7;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileName = "Dag_32_Fletning/src/Opg_7/personer.txt";
        System.out.println(linFileSearchPerson(fileName, "Blankholm"));
    }

    public static String linFileSearchPerson(String fileName, String
            target) {
        String result = "";
        File file = new File(fileName);
        try {
            Scanner scanner = new Scanner(file);
            boolean found = false;

            while(scanner.hasNextLine() && !found) {
                scanner.next();
                String firstName = scanner.next();
                String lastName = scanner.next();
                if(lastName.equals(target)) {
                    found = true;
                    result = firstName + " " + lastName;
                }
            }
        }
        catch (IOException e) {
            System.out.println(e);
        }
        return result;
    }
}
