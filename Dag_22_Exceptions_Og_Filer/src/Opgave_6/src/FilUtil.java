package Opgave_6.src;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class FilUtil {
    public int max(String fileName) {
        int max = Integer.MIN_VALUE;
        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextInt()) {
                int num = scanner.nextInt();
                if (num > max) {
                    max = num;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
        return max;
    }

    public int min(String fileName){
        int min = Integer.MAX_VALUE;
        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextInt()) {
                int num = scanner.nextInt();
                if (num < min) {
                    min = num;
                }
            }
        } catch (IOException e) {
            System.out.println(e);
        }

        return min;
    }

    public double gennemsnit(String fileName) throws IOException {
        double count = 0;
        double sum = 0;
        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextInt()) {
                sum += scanner.nextInt();
                count++;
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
        return sum/count;
    }
}
