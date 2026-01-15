import java.util.Scanner;

public class Opg2_d {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Indtast hvor mange tal du vil indtaste");
        int amount = scanner.nextInt();
        printRepeating(amount);
    }

    public static void printRepeating(int amount){
        Scanner scanner = new Scanner(System.in);
        int lastNum = 0;
        boolean checkRepeating = true;
        String repeatingNumbers = "";
        for (int i = 0; i < amount; i++) {
            System.out.println("Indtast " + (amount - i) + " mere heltal mellem 1 og 99");
            int num = scanner.nextInt();
            while (num < 1 || num > 99) {
                System.out.println("Tal er ikke mellem 1 og 99, prøv igen");
                num = scanner.nextInt();
            }
            if(lastNum != num) {
                checkRepeating = true;
            }
            else if(checkRepeating){
                repeatingNumbers += num + " ";
                checkRepeating = false;
            }
            lastNum = num;
        }
        System.out.println(repeatingNumbers);
    }
}
