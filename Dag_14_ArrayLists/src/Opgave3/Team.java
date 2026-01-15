package Opgave3;

import java.util.ArrayList;

public class Team {
    private String name;
    private ArrayList<Player> players;

    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player p) {
        players.add(p);
    }

    public void printPlayers() {
        for(Player p : players) {
            System.out.println(p);
        }
    }

    public double calcAverageAge() {
        int totalAge = 0;
        for(Player p : players) {
            totalAge += p.getAge();
        }
        return (double) totalAge / players.size();
    }

    public int calcTotalScore() {
        int totalScore = 0;
        for(Player p : players) {
            totalScore += p.getScore();
        }
        return totalScore;
    }

    public int calcOldPlayersScore(int ageLimit) {
        int totalScore = 0;
        for(Player p : players) {
            if(p.getAge() > ageLimit) {
                totalScore += p.getScore();
            }
        }
        return totalScore;
    }

    public int maxScore() {
        int maxScore = 0;
        for(Player p : players) {
            if(p.getScore() > maxScore) {
                maxScore = p.getScore();
            }
        }
        return maxScore;
    }

    public ArrayList<String> bestPlayerNames() {
        int maxScore = maxScore();
        ArrayList<String> names = new ArrayList<>();
        for(Player p : players) {
            if(p.getScore() == maxScore) {
                names.add(p.getName());
            }
        }
        return names;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public String toString() {
        return "Team(" + name + ")";
    }
}
