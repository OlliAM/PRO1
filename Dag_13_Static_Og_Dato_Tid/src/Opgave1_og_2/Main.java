package Opgave1_og_2;

public class Main {
    public static void main(String[] args) {
        System.out.println(BankAccount.getAccounts());
        BankAccount b1 = new BankAccount(100);
        System.out.println(b1.getId());
        System.out.println(BankAccount.getAccounts());
        BankAccount b2 = new BankAccount(200);
        BankAccount b3 = new BankAccount(300);
        BankAccount b4 = new BankAccount(500);
        System.out.println(BankAccount.getAccounts());
        System.out.println(b3.getId());
        BankAccount b5 = new BankAccount(100);
        BankAccount b6 = new BankAccount(100);
        BankAccount b7 = new BankAccount(100);
        BankAccount b8 = new BankAccount(100);
        BankAccount b9 = new BankAccount(100);
        BankAccount b10 = new BankAccount(100);
        BankAccount b11 = new BankAccount(100);
        System.out.println(b1.getBalance());
        System.out.println(b1.getBalance(10));
        System.out.println(b11.getBalance(10));
    }
}
