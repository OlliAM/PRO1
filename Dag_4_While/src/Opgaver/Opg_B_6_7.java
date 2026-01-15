package Opgaver;

import java.text.DecimalFormat;

public class Opg_B_6_7 {
    public static void main(String[] args) {
        System.out.println(futureInvestmentValue(10000, (0.05/12), 30));
    }

    public static double futureInvestmentValue(double investmentAmount, double monthlyInterestRate, int years) {
        int year = 1;
        DecimalFormat df = new DecimalFormat("#.##");
        System.out.println("Years           Future Value");
        while(year < years) {
            double value = investmentAmount * Math.pow((1 + monthlyInterestRate), (year * 12));
            System.out.println("Year " + year + "        " + df.format(value));
            year++;
        }
        double value = investmentAmount * Math.pow((1 + monthlyInterestRate), (years * 12));
        System.out.println("Year " + years + "        " + df.format(value));
        return value;
    }
}
