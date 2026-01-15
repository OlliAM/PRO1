package Opgaver;

public class Opg2_a {
    public static void main(String[] args) {
        printPowersOfTwo();
    }

    public static void printPowersOfTwo() {
        int exp = 0;
        int result = 1;

        while(exp <= 20) {
            System.out.println(result);
            result *= 2;
            exp++;
        }
        System.out.println(Math.pow(2,20));
    }
}
