package Opgave_4;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class Opgave4 {
    public static void main(String[] args) {
        try {
            String fileName = "C:\\Users\\olli9\\Skrivebord\\Datamatiker\\Sem1\\Pro1\\Projekter\\Pro1\\Dag_22_Exceptions_Og_Filer\\src\\Opgave_4\\Opgave4.txt";
            PrintWriter printWriter = new PrintWriter(fileName);

            for(int i = 1; i < 100; i += 2) {
                printWriter.println(i);
            }

            printWriter.flush();
            printWriter.close();

            System.out.println("Opgave4.txt er lavet");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
