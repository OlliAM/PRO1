package Opgave2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StopWatch s1 = new StopWatch();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press any key to start the stopwatch");
        scanner.nextLine();
        s1.start();
        System.out.println("Press any key to stop the stopwatch");
        scanner.nextLine();
        s1.stop();
        System.out.println(s1.elapsedTime() + " seconds");
    }
}
