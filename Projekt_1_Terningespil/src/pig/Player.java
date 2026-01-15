package pig;

import java.util.Scanner;

public class Player {
    private String name;
    private Die die1;
    private Die die2;
    private int sum;
    private int points;
    private int noOfRolls;
    private int noOfWins;

    public Player(String name) {
        this.name = name;
        this.die1 = new Die();
        this.die2 = new Die();
    }

    public void throwDie() {
        die1.roll();
        die2.roll();
        sum = die1.getFaceValue() + die2.getFaceValue();
    }

    public void resetPoints() {
        points = 0;
}

    public void playRound() {
        Scanner scanner = new Scanner(System.in);
        int roundScore = 0;
        boolean keepRolling = true;

        while(keepRolling) {
            throwDie();
            System.out.println("Rolling...\nYou rolled " + die1.getFaceValue() + " and " + die2.getFaceValue());
            if(die1.getFaceValue() != 1 && die2.getFaceValue() != 1) {
                roundScore += sum;
                System.out.println("Current score this round: " + roundScore);
                noOfRolls++;
                System.out.println("Keep rolling? Type 'n' to finish your turn");
                String input = scanner.nextLine();
                if(input.equalsIgnoreCase("n")) {
                    keepRolling = false;
                }
            }
            else if(die1.getFaceValue() == 1 || die2.getFaceValue() == 1) {
                System.out.println("You rolled a 1, and gain no points this round");
                roundScore = 0;
                keepRolling = false;
            }
            else {
                System.out.println("You rolled two 1's, and lose all your accumulated points");
                roundScore = 0;
                points = 0;
            }
        }
        System.out.println("Total points gained this turn: " + roundScore + "\n");
        points += roundScore;
    }

    public void win() {
        noOfWins++;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public int getNoOfRolls() {
        return noOfRolls;
    }

    public int getNoOfWins() {
        return noOfWins;
    }
}
