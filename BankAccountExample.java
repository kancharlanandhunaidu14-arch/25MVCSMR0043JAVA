package Labprograms.bankaccount03;

import java.util.Arrays;

class BankAccount {
    private double balance;

    // setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;

        } else {
            System.out.println("negative balance are not allowed ");
        }
    }

    // Getter method
    public double getBalance() {
        return balance;
    }
}

public class BankAccountExample {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();

        // setting valid balance
        b1.setBalance(43000);
        System.out.println("Balance :" + b1.getBalance());

        // trying to set negative balance
        b1.setBalance(-2900);
        System.out.println("Balance:" + b1.getBalance());

    }
}
