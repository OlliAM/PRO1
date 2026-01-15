package rolltwodice;

import rollonedie.Die;

import java.util.Scanner;

public class Player {
    private Die die1;
    private Die die2;
    private int rollCount;
    private int sum;
    private int totalSum;
    private int sameEyes;
    private int largestSum;
    private int[] faceValueCounts;
    private double averageSum;

    public Player() {
        this.die1 = new Die();
        this.die2 = new Die();
        totalSum = 0;
        sameEyes = 0;
        largestSum = 0;
        faceValueCounts = new int[7];
        averageSum = 0;
    }

    public int getRollCount() {
        return rollCount;
    }

    public void throwDice() {
        die1.roll();
        die2.roll();
        rollCount++;

        int die1Value = die1.getFaceValue();
        int die2Value = die2.getFaceValue();
        sum = die1Value + die2Value;
        totalSum += sum;

        if(die1Value == die2Value) {
            sameEyes++;
        }

        if(sum > largestSum) {
            largestSum = sum;
        }

        faceValueCounts[die1Value]++;
        faceValueCounts[die2Value]++;

        averageSum = (double) totalSum / rollCount;
    }

    public int getSum() {
        return sum;
    }

    public int getTotalSum() {
        return totalSum;
    }

    public int getSameEyes() {
        return sameEyes;
    }

    public int getLargestSum() {
        return largestSum;
    }

    public int[] getFaceValueCounts() {
        return faceValueCounts;
    }

    public double getAverageSum() {
        return averageSum;
    }

    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Roll?");
        scanner.nextLine();
        boolean finished = false;
        while (!finished) {
            throwDice();
            System.out.printf("Rolling... %d and %d\n", die1.getFaceValue(), die2.getFaceValue());
            System.out.println("Roll again? (Y/n)");
            String again = scanner.nextLine();
            if (again.toLowerCase().equals("n")) {
                finished = true;
            }
        }
    }

}
