package Opg_6;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileName1 = "Dag_32_Fletning/src/Opg_6/tal1.txt";
        String fileName2 = "Dag_32_Fletning/src/Opg_6/tal2.txt";
        String fileNameNy = "Dag_32_Fletning/src/Opg_6/resultat.txt";

        findFællesTal(fileName1, fileName2, fileNameNy);
    }

    public static void findFællesTal(String fileName1, String fileName2, String fileNameNy) {
        File file1 = new File(fileName1);
        File file2 = new File(fileName2);
        try {
            Scanner scan1 = new Scanner(file1);
            Scanner scan2 = new Scanner(file2);
            PrintWriter writer = new PrintWriter(fileNameNy);
            boolean incrementList1 = true;
            boolean incrementList2 = true;
            int i = 0;
            int j = 0;

            while((scan1.hasNext() || !incrementList1) && (scan2.hasNext() || !incrementList2)) {
                if(incrementList1) {
                    while(!scan1.hasNextInt()) {
                        scan1.nextLine();
                    }
                    i = scan1.nextInt();
                }
                if(incrementList2) {
                    while (!scan2.hasNextInt()) {
                        scan2.nextLine();
                    }
                    j = scan2.nextInt();
                }
                System.out.println("i: " + i);
                System.out.println("j " + j);
                if(i < j) {
                    incrementList1 = true;
                    incrementList2 = false;
                }
                else if(i > j) {
                    incrementList1 = false;
                    incrementList2 = true;
                }
                else {
                    writer.println(i);
                    incrementList1 = true;
                    incrementList2 = true;
                }
            }

            writer.flush();
            writer.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}
