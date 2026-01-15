package Opgaver;

public class Opg1_a {
    public static void main(String[] args) {
        int x = 2;
        int sum = 0;
        while (x <= 100) {
            sum += x;
            x += 2;
        }
        System.out.println("Summen af alle lige tal mellem 2 og 100 (inklusiv) er " + sum);
    }
}
