package Opgave_5;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Opgave5 {
    public static void main(String[] args) {
        try {
            String fileName = "C:\\Users\\olli9\\Skrivebord\\Datamatiker\\Sem1\\Pro1\\Projekter\\Pro1\\Dag_22_Exceptions_Og_Filer\\src\\Opgave_5\\Opgave5.txt";
            PrintWriter printWriter = new PrintWriter(fileName);
            Scanner scanner = new Scanner(System.in);
            boolean loopRunning = true;
            System.out.println("Skriv positive tal en efter en. Skriv -1 for at stoppe.");
                while(loopRunning) {
                    System.out.println("Skriv næste tal");
                    try {
                        int num = scanner.nextInt();
                        if (num < -1) {
                            System.out.println("Input skal være et positivt tal");
                        }
                        else if (num == -1) {
                            loopRunning = false;
                        } else {
                            printWriter.println(num);
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Input skal være et positivt tal");
                        scanner.next();
                    }
                }

            printWriter.flush();
            printWriter.close();

            System.out.println("Opgave4.txt er lavet");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
