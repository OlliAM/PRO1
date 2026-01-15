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
        noOfRolls++;
    }

    public void resetPoints() {
        points = 0;
}

    public void playRound() {
        Scanner scanner = new Scanner(System.in);
        int roundScore = 0;
        boolean keepRolling = true;

        while(keepRolling) { //Keeps rolling the dice, until the player chooses to stop, or they roll a 1
            throwDie();
            System.out.println("Rolling...\nYou rolled " + die1.getFaceValue() + " and " + die2.getFaceValue());
            //Increments the round score with the sum of the two dice, as long as none of the rolls are 1
            if(die1.getFaceValue() != 1 && die2.getFaceValue() != 1) {
                roundScore += sum;
                System.out.println("Current score this round: " + roundScore);
                System.out.println("Keep rolling? Type 'n' to finish your turn");
                String input = scanner.nextLine();
                if(input.equalsIgnoreCase("n")) {
                    keepRolling = false;
                }
            }
            //If both dice are 1, the total score is reset to 0, the round score is set to 0 and the turn ends.
            else if(die1.getFaceValue() == 1 && die2.getFaceValue() == 1) {
                System.out.println("You rolled two 1's, and lose all your accumulated points");
                roundScore = 0;
                points = 0;
                keepRolling = false;
            }
            //If only 1 of the dice is 1, the round score is set to 0 and the turn ends.
            else {
                System.out.println("You rolled a 1, and gain no points this round");
                roundScore = 0;
                keepRolling = false;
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
