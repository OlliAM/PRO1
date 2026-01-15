package craps;

import java.util.Scanner;

public class Player {
    private Die die1;
    private Die die2;
    private int sum;
    private int noOfGames;
    private int noOfWins;
    private int noOfLosses;

    public Player() {
        this.die1 = new Die();
        this.die2 = new Die();
    }

    public void throwDie() {
        die1.roll();
        die2.roll();
        sum = die1.getFaceValue() + die2.getFaceValue();
    }

    public void play() {
        boolean isPlaying = true;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Start");
        scanner.nextLine();
        int point = 0;
        while (isPlaying) {
            throwDie();
            System.out.println("Come out roll: " + sum);
            if (sum == 7 || sum == 11) {
                System.out.println("You win!");
                noOfWins++;
            } else if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("You lose!");
                noOfLosses++;
            } else {
                point = sum;
            }

            while (point != 0){
                throwDie();
                System.out.printf("Rolling... %d\n", sum);
                if(sum == point) {
                    System.out.println("You rolled " + point + " again. You win!");
                    noOfWins++;
                    point = 0;
                }
                else if (sum == 7) {
                    System.out.println("You rolled 7. You lose.");
                    noOfLosses++;
                    point = 0;
                }
            }
            noOfGames++;
            System.out.println("Play again? (Y/n)");
            String again = scanner.nextLine();
            if (again.toLowerCase().equals("n")) {
                isPlaying = false;
            }
        }
    }

    public int getNoOfGames() {
        return noOfGames;
    }

    public int getNoOfWins() {
        return noOfWins;
    }

    public int getNoOfLosses() {
        return noOfLosses;
    }
}
