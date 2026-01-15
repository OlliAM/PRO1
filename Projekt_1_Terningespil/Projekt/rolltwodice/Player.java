package rolltwodice;

import java.util.Scanner; //

public class Player {

    // class variables:
    private Die die1;
    // Our die class variables - Creates the first dice we are playing with
    private Die die2;
    // Our die class - Creates the second dice we are playing with
    private int sum;
    // Creates a result of the dices
    private int totalsum;
    // Creates a result for the total sum from the two dices
    private int rollCount;
    //creates a type variable roll count for the end result of amounts plays
    private int sameEyes;
    // creates a type variable for same eyes that would count the amount of dices with same eyes
    private int averageSum;
    // declare an integer array eyes count
    private int[] eyesCount;

    private int maxSum;


    public Player() {
        this.die1 = new Die(); //Specifies a value to die1 - dice 1
        this.die2 = new Die(); //Specifies a value to die2 - dice 2
        this.sum = 0; // Always give them a start value

        this.eyesCount = new int[7];
        //initialized array - the value is 7 - so it starts from 0-6

    }

    public int getRollCount() {
        // Creates a return for how many times the dice has been rolled
        return rollCount;
        // return: means to give a value back to the user
    }

    public void throwDie() {
        die1.roll(); // Calls roll method in the die class for die1
        die2.roll(); // calls roll method in the die class for die 2
        sum = die1.getFaceValue() + die2.getFaceValue(); // creates a result for the sum variable with the two dices

        totalsum = totalsum + sum;
        // Result of the total sum from every roll count

        if (die1.getFaceValue() == die2.getFaceValue()){
            sameEyes ++; // sameEyes + 1 - Counts when the two dice have same amount of eyes
        }
        rollCount++; // updates the roll count

        averageSum = totalsum / rollCount;


        eyesCount[die1.getFaceValue()]++;
        //adds to the 1 value that's stored in the array corresponding to the face value of die1
        eyesCount[die2.getFaceValue()]++;
        //adds to the 1 value that's stored in the array corresponding to the face value of die2

        if (sum > maxSum){
            maxSum = sum;
        }
    }

    public int getTotalsum(){
        return totalsum;
        // will create a result for the user - output value
    }

    public int getSameEyes(){
        return sameEyes;
        // Change to public and not private; would make the value changeable if public and not private
        // will create a result for the user of same eyes - output value
    }

    public int getAverageSum(){

        return averageSum;
    }

    public int[] getEyesCount(){

        return eyesCount;
    }

    public int getMaxSum(){
        return maxSum;
    }

    public void play() { //(method)
        Scanner scanner = new Scanner(System.in); // Reads the users input
        System.out.println("Roll?"); //Outputs the question for roll
        boolean finished = false; // Creates a data type from boolean to determine if the game should run
        String input = scanner.nextLine(); //Scans the input from user
        if (input.toLowerCase().equals("n")) { //if user input is "n" the boolean is updated to true
            finished = true;
        }
        while (!finished) { //If input is everything but "n" the dice roll continues
            throwDie(); // calls for the method throwdie
            System.out.printf("Rolling... %d %d\n", die1.getFaceValue(), die2.getFaceValue());
            // Prints the "Rolling" and the die value for die1 and die2
            System.out.println("The sum of the two dice: " + sum);
            System.out.println("Roll again? (Y/n)");
            // If the input is everything but "n" the rolling continues - Continues to if statement

            String again = scanner.nextLine();
            if (again.toLowerCase().equals("n")) {
                finished = true;
            }
        }
    }
}
