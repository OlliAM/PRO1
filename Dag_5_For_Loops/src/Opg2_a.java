import java.util.Scanner;

public class Opg2_a {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast hvor mange tal du vil indtaste");
        int amount = scanner.nextInt();
        printStats(amount);
    }

    //a) Lav et program, der indlæser tallene og udskriver det største tal, det mindste
    //tal, antal lige tal og antal ulige tal.

    public static void printStats(int amount) {
        int lowest = 100;
        int highest = 0;
        int amountEven = 0;
        int amountOdd = 0;
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < amount; i++) {
            System.out.println("Indtast " + (amount-i) + " mere heltal mellem 1 og 99");
            int num = scanner.nextInt();
            while(num < 1 || num > 99) {
                System.out.println("Tal er ikke mellem 1 og 99, prøv igen");
                num = scanner.nextInt();
            }
            if (lowest > num) lowest = num;
            if (highest < num) highest = num;
            if (num % 2 == 0) amountEven++;
            else amountOdd++;
        }

        System.out.println("The lowest number you typed was " + lowest);
        System.out.println("The highest number you typed was " + highest);
        System.out.println("The amount of even numbers was " + amountEven);
        System.out.println("The amount of odd numbers was " + amountOdd);
    }
}
