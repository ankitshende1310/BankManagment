package model;

package model;

import exception.InsufficientBalanceException;

public class FixedDepositAccount extends Account {

    public FixedDepositAccount(int accNo, String name, String password, double balance) {
        super(accNo, name, password, balance);
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {
        throw new InsufficientBalanceException(
            "Withdrawal not allowed in Fixed Deposit Account");
    }
}