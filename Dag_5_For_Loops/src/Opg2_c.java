import java.util.Scanner;

public class Opg2_c {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast hvor mange tal du vil indtaste");
        int amount = scanner.nextInt();
        amountOfMax(amount);
    }

    public static void amountOfMax(int amount) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int max = 0;
        for (int i = 0; i < amount; i++) {
            System.out.println("Indtast " + (amount - i) + " mere heltal mellem 1 og 99");
            int num = scanner.nextInt();
            while (num < 1 || num > 99) {
                System.out.println("Tal er ikke mellem 1 og 99, prøv igen");
                num = scanner.nextInt();
            }
            if(max < num) {
                max = num;
                count = 1;
            }
            else if(max == num) {
                count++;
            }
        }
        System.out.println("Det højeste tal er " + max + " og det forekommer " + count + " gange");
    }
}
