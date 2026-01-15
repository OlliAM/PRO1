package Opgave_4;

import java.util.ArrayList;

public class SwimmerApp {
    
    public static void main(String[] args) {
        ArrayList<Double> lapTimes = new ArrayList<>();
        lapTimes.add(1.02);
        lapTimes.add(1.01);
        lapTimes.add(0.99);
        lapTimes.add(0.98);
        lapTimes.add(1.02);
        lapTimes.add(1.04);
        lapTimes.add(0.99);

        lapTimes = new ArrayList<>();
        lapTimes.add(1.05);
        lapTimes.add(1.01);
        lapTimes.add(1.04);
        lapTimes.add(1.06);
        lapTimes.add(1.08);
        lapTimes.add(1.04);
        lapTimes.add(1.02);

        lapTimes = new ArrayList<>();
        lapTimes.add(1.03);
        lapTimes.add(1.01);
        lapTimes.add(1.02);
        lapTimes.add(1.05);
        lapTimes.add(1.03);
        lapTimes.add(1.06);
        lapTimes.add(1.03);
        Swimmer mikkel = new Swimmer("Mikkel", 1993, lapTimes, "AIA-Tranbjerg");

        TrainingPlan planA = new TrainingPlan('A', 16, 10);
        Swimmer jan = planA.createSwimmer("Jan", 1994, lapTimes, "AGF");
        Swimmer bo = planA.createSwimmer("Bo", 1995, lapTimes, "Lyseng");

        System.out.println("Players in plan A:");
        for (Swimmer swimmer : planA.getSwimmers()) {
            System.out.println(swimmer);
        }
    }
    
}
