package Opgaver;

import java.util.Random;
import java.util.Scanner;

public class Opg_8 {
    public static void main(String[] args) {
        while(true) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose a move. Rock, paper or scissors?");
        String move = scanner.nextLine().toLowerCase();
        if(!move.equals("rock") && !move.equals("paper") && !move.equals("scissors")) {
            System.out.println("Please write either rock, paper or scissors");
        }

            rps(move);

        }
    }

    public static void rps(String myMove) {
        String move;
        Random random = new Random();
        int num = random.nextInt(3);
        move = switch (num) {
            case 0 -> "rock";
            case 1 -> "paper";
            case 2 -> "scissors";
            default -> "I fucked up";
        };
        System.out.println("CPU used " + move + " against your " + myMove);
        String print;

        boolean bothSame = (move.equals("rock") && myMove.equals("rock")) || (move.equals("paper") &&
                myMove.equals("paper")) || (move.equals("scissors") && myMove.equals("scissors"));
        boolean youWin = (myMove.equals("rock") && move.equals("scissors")) || (myMove.equals("scissors") &&
                move.equals("paper")) || (myMove.equals("paper") && move.equals("rock"));

        if (bothSame) print = "It's a tie";
        else if (youWin) print = "You win!";
        else print = "You lose :(";
        System.out.println(print);
    }
}
