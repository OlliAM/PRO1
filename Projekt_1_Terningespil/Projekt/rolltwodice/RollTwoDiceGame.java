package rolltwodice;


public class RollTwoDiceGame {
    public static void main(String[] args) {
        printRules(); //Prints out the rules from the constructor in printRules
        System.out.println();

        Player player = new Player(); // Creates an object from player type - from the player class
        System.out.println("Playing RollTwoDiceGame.");
        player.play(); // Goes to player class and calls the play method

        printResults(player); // prints the result from the method player
        System.out.println();

        System.out.println("Thank you for playing RollTwoDie.");
    }

    public static void printRules() {
        System.out.println("=====================================================");
        System.out.println("Rules of RollTwoDice:");
        System.out.println("The player throws two dice as long as he/she wants.");
        System.out.println("=====================================================");
    }

    public static void printResults(Player player) {
        System.out.println("Results");
        System.out.println("-------");
        System.out.println("Roll count: " + player.getRollCount());
        System.out.println("The total sum: " + player.getTotalsum());
        System.out.println("The same roll count: " + player.getSameEyes());
        System.out.println("The average sum: " + player.getAverageSum());
        System.out.println("The max sum: " + player.getMaxSum());
        for (int i = 1; i < player.getEyesCount().length; i++){
            System.out.println("Number of times we've seen: " + i + ": " + player.getEyesCount() [i]);

        }
    }

}