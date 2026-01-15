package Opgave3;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Ib", 22);
        Player p2 = new Player("Ole", 21);
        Player p3 = new Player("Mikkel", 25);
        Player p4 = new Player("Oliver", 28);

        p1.setScore(20);
        p2.setScore(7000);
        p3.setScore(200);
        p4.setScore(200);

        Team team1 = new Team("FCK");
        team1.addPlayer(p1);
        team1.addPlayer(p2);
        team1.addPlayer(p3);
        team1.addPlayer(p4);

        System.out.println(team1);

        System.out.println("Players: ");
        team1.printPlayers();

        System.out.println("Average age: " + team1.calcAverageAge());

        System.out.println();

        System.out.println("Total score: " + team1.calcTotalScore());

        System.out.println("Total score for grandpas: " + team1.calcOldPlayersScore(24));

        System.out.println("Max score: " + team1.maxScore());

        System.out.println("Best scoring players: " + team1.bestPlayerNames());
    }
}
