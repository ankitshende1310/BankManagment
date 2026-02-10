package model;

package model;


import exception.InsufficientBalanceException;

public class CurrentAccount extends Account {

    private static final double MIN_BALANCE = 1000;

    public CurrentAccount(int accNo, String name, String password, double balance) {
        super(accNo, name, password, balance);
    }

    @Override
    public synchronized void withdraw(double amount)
            throws InsufficientBalanceException {
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException(
                "Minimum balance of ₹1000 must be maintained");
        }
        balance -= amount;
        passbook.add("Current Withdraw ₹" + amount + " | Balance ₹" + balance);
    }
}