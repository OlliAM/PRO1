package craps;


public class CrapsGame {
    public static void main(String[] args) {
        printRules();
        System.out.println();

        Player player = new Player();
        System.out.println("Playing Craps.");
        player.play();

        printResults(player);
        System.out.println();

        System.out.println("Thank you for playing Craps.");
    }

    public static void printRules() {
        System.out.println("=====================================================");
        System.out.println("Rules of Craps:");
        System.out.println("The player throws two dice as a come out roll.\n" +
                "If the come out roll is 7 or 11, the player wins.\n" +
                "If the come out roll is 2, 3 or 12, the player loses.\n" +
                "If the come out roll is anything else, the player has to keep rolling until they roll the same as" +
                "their come out roll to win.\n" +
                "If they roll 7 beforehand, they lose.");
        System.out.println("=====================================================");
    }

    public static void printResults(Player player) {
        System.out.println("Results");
        System.out.println("-------");
        System.out.println("Number of games: " + player.getNoOfGames());
        System.out.println("Number of wins: " + player.getNoOfWins());
        System.out.println("Number of losses: " + player.getNoOfLosses());
    }
}
