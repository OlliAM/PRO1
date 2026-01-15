import java.util.Scanner;

public class Opg2_b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast hvor mange tal du vil indtaste");
        int amount = scanner.nextInt();
        printSum(amount);
    }

    public static void printSum(int amount) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        for (int i = 0; i < amount; i++) {
            System.out.println("Indtast " + (amount - i) + " mere heltal mellem 1 og 99");
            int num = scanner.nextInt();
            while (num < 1 || num > 99) {
                System.out.println("Tal er ikke mellem 1 og 99, prøv igen");
                num = scanner.nextInt();
            }
            sum += num;
            System.out.println("Current sum = " + sum);
        }
    }
}
