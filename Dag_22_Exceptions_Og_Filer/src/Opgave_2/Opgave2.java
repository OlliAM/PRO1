package Opgave_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Opgave2 {
    public static void main(String[] args) {
        try {
            String fileName = "C:\\Users\\olli9\\Skrivebord\\Datamatiker\\Sem1\\Pro1\\Projekter\\Pro1\\Dag_22_Exceptions_Og_Filer\\src\\tal.txt";
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                //Printer tal * 2 hvis linjen er en int, ellers printer den bare linjen
                try {
                    int num = Integer.parseInt(line);
                    System.out.println(num * 2);
                } catch(NumberFormatException e) {
                    System.out.println(line);
                }
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Ukendt fil");
        }

    }
}
