package model;

import exception.InsufficientBalanceException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public abstract class Account {

    protected int accountNumber;
    protected String name;
    protected String password;
    protected double balance;
    protected ArrayList<String> passbook;
    protected int userTransactionCount = 0;
    
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public Account(int accNo, String name, String password, double balance) {
        this.accountNumber = accNo;
        this.name = name;
        this.password = password;
        this.balance = balance;
        this.passbook = new ArrayList<>();
        passbook.add("Account opened with ₹" + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getPassword() {
        return password;
    }
    protected synchronized void addTransaction(String message) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        passbook.add("[" + timestamp + "] " + message);
    }
    
    
    protected synchronized void logUserTransaction(String message) {

        userTransactionCount++;

        if (userTransactionCount == 1) {
            passbook.add(message);
        } else {
            passbook.add("[" +
                    LocalDateTime.now().format(FORMATTER) +
                    "] " + message);
        }
    }
    public synchronized double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
        passbook.add("Deposited ₹" + amount + " | Balance ₹" + balance);
    }

    public abstract void withdraw(double amount)
            throws InsufficientBalanceException;

    public ArrayList<String> getPassbook() {
        return passbook;
    }
}