package model;

import exception.InsufficientBalanceException;

public class SavingsAccount extends Account {

    public SavingsAccount(int accNo, String name, String password, double balance) {
        super(accNo, name, password, balance);
    }

    @Override
    public synchronized void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
        balance -= amount;
        addTransaction("Withdrawn ₹" + amount + " | Balance ₹" + balance);
    }
}