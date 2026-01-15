package Opgave1_og_2;

public class BankAccount {
    private double balance;
    private int id;
    private static int accounts;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
        accounts++;
        id = accounts;
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        balance -= amount;
    }
    public double getBalance() {
        return balance;
    }

    public double getBalance(int years) {
        double interest;
        if(id <= 10) {
           interest = 0.05;
        }
        else {
            interest = 0.035;
        }
        double newBalance = balance;
        for (int i = 0; i < years; i++) {
            newBalance += newBalance * interest;
        }
        return newBalance;
    }

    public int getId() {
        return id;
    }

    public static int getAccounts() {
        return accounts;
    }

}
