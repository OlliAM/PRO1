package GruppeOpg;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();

        players.add(new Player("Alice", 1.70, 60.5, 12));
        players.add(new Player("Bob", 1.85, 78.0, 8));
        players.add(new Player("Charlie", 1.80, 75.2, 15));
        players.add(new Player("Diana", 1.65, 58.0, 10));
        players.add(new Player("Ethan", 1.90, 85.0, 20));
        players.add(new Player("Fiona", 1.68, 62.3, 5));
        players.add(new Player("George", 1.75, 70.1, 11));
        players.add(new Player("Hannah", 1.72, 64.7, 10));

        System.out.println(findPlayerLinear(players, 9));
        System.out.println(findPlayerBinary(players, 11));
    }

    public static Player findPlayerLinear(ArrayList<Player> players, int score) {
        Player player = null;
        int i = 0;
        while(player == null && i < players.size()) {
            Player currentPlayer = players.get(i);
            if(currentPlayer.getScoredGoals() == score) {
                player = currentPlayer;
            }
            i++;
        }
        return player;
    }

    public static Player findPlayerBinary(ArrayList<Player> players, int score) {
        players.sort(Comparator.comparing(Player::getScoredGoals));
        Player player = null;
        int left = 0;
        int right = players.size() -1;

        while(player == null && left <= right) {
            int middle = (left + right)/2;
            Player currentPlayer = players.get(middle);
            if(currentPlayer.getScoredGoals() == score) {
                player = currentPlayer;
            }
            else if(currentPlayer.getScoredGoals() > score) {
                right = middle - 1;
            }
            else {
                left = middle + 1;
            }
        }
        return player;
    }
}
