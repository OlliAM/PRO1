package rolltwodice;

public class RollTwoDiceGame {
    public static void main(String[] args) {
        printRules();
        System.out.println();

        Player player = new Player();
        System.out.println("Playing RollTwoDice.");
        player.play();

        printResults(player);
        System.out.println();

        System.out.println("Thank you for playing RollTwoDice.");
    }

    public static void printRules() {
        System.out.println("=====================================================");
        System.out.println("Rules of RollOneDie:");
        System.out.println("The player throws one die as long as he/she wants.");
        System.out.println("=====================================================");
    }

    public static void printResults(Player player) {
        System.out.println("Results");
        System.out.println("-------");
        System.out.println("Roll count: " + player.getRollCount());
        System.out.println("Sum of two dice: " + player.getSum());
        System.out.println("Total sum for all rolls: " + player.getTotalSum());
        System.out.println("Amount of times the dice have rolled the same: " + player.getSameEyes());
        System.out.println("Largest sum in one roll: " + player.getLargestSum());
        String s = "";
        for(int i = 1; i <= 6; i++) {
            s += i + ": " + player.getFaceValueCounts()[i] + ", ";
        }
        System.out.println(s.substring(0, s.length()-2));
        System.out.println("Average sum: " + player.getAverageSum());
        System.out.println("Roll again? (Y/n)");
    }
}
