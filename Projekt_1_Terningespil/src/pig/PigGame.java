package pig;

import java.util.Scanner;

public class PigGame {
    private int noOfGames;
    private int totalRounds;

    public void playGame() {
        boolean keepPlaying = true;
        noOfGames = 0;
        totalRounds = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please type in the name of the first player");
        String name = scanner.nextLine();
        Player player1 = new Player(name);

        System.out.println("Now please type in the name of the second player");
        name = scanner.nextLine();
        Player player2 = new Player(name);
        System.out.println(player1.getName() + " and " + player2.getName() + " are now playing Pig game. Ready?");
        scanner.nextLine();

        while(keepPlaying) {
            System.out.println("How many points do you want to play to?");
            int threshhold = scanner.nextInt();
            if(threshhold > 100) {
                System.out.println("Du er sindssyg. Point threshold = 100");
                threshhold = 100;
            }
            else if(threshhold <= 0) {
                System.out.println("Kan ikke være under 1. Point threshold = 1");
            }
            else {
                System.out.println("Point threshold = " + threshhold);
            }

            int noOfRounds = 0;
            while(player1.getPoints() < threshhold && player2.getPoints() < threshhold) {
                noOfRounds++;
                System.out.println("Round " + noOfRounds);
                System.out.println(player1.getName() + "'s turn");
                scanner.nextLine();
                player1.playRound();
                scanner.nextLine();

                System.out.println(player2.getName() + "'s turn");
                scanner.nextLine();
                player2.playRound();
                scanner.nextLine();

                System.out.println("Round " + noOfRounds + " ends with the following scores:");
                System.out.println(player1.getName() + ": " + player1.getPoints());
                System.out.println(player2.getName() + ": " + player2.getPoints());
                System.out.println();
            }

            getWinner(player1, player2);
            System.out.println("Do you want to play again? Type 'n' to end the session");
            String input = scanner.nextLine();
            if(input.equalsIgnoreCase("n")) {
                keepPlaying = false;
            }
            noOfGames++;
            player1.resetPoints();
            player2.resetPoints();
            totalRounds += noOfRounds;
        }
        printResults(player1, player2);
    }

    private void getWinner(Player player1, Player player2) {
        if(player1.getPoints() > player2.getPoints()) {
            System.out.println(player1.getName() + " won with " + player1.getPoints() + " points!");
            System.out.println("Better luck next time, " + player2.getName());
            player1.win();
        }
        else if(player2.getPoints() > player1.getPoints()) {
            System.out.println(player2.getName() + " won with " + player2.getPoints() + " points!");
            System.out.println("Better luck next time, " + player1.getName());
            player2.win();
        }
        else {
            System.out.println("You both ended the game with " + player1.getPoints() + " points.");
            System.out.println("There are no winners in ties!");
        }
    }

    public void printResults(Player player1, Player player2) {
        System.out.println("Results");
        System.out.println("-------");
        System.out.println("Number of games: " + noOfGames);
        System.out.println(player1.getName() + " wins: " + player1.getNoOfWins());
        System.out.println(player2.getName() + " wins: " + player2.getNoOfWins());
        System.out.println(player1.getName() + "'s average number of rolls per round: " +
                (double) player1.getNoOfRolls() / (double) totalRounds);
        System.out.println(player2.getName() + "'s average number of rolls per round: " +
                (double) player2.getNoOfRolls() / (double) totalRounds);
    }
}
