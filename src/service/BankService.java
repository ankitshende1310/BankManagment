package service;

import exception.*;
import model.*;
import repository.*;

import java.util.Collection; 

public class BankService {

    private AccountRepository repo = new AccountRepositoryImpl();
    private int accCounter = 1001;

    // -------- USER --------
    public Account createAccount(String type, String name,
                                 String password, double balance)
            throws InvalidAccountTypeException {

        Account acc;

        switch (type.toLowerCase()) {
            case "savings":
                acc = new SavingsAccount(accCounter++, name, password, balance);
                break;
            case "current":
                acc = new CurrentAccount(accCounter++, name, password, balance);
                break;
            case "fd":
                acc = new FixedDepositAccount(accCounter++, name, password, balance);
                break;
            default:
                throw new InvalidAccountTypeException("Invalid Account Type");
        }

        repo.save(acc);
        return acc;
    }

    public Account userLogin(int accNo, String password)
            throws InvalidCredentialsException {

        Account acc = repo.findByAccountNumber(accNo);
        if (acc == null || !acc.getPassword().equals(password)) {
            throw new InvalidCredentialsException("Invalid Login");
        }
        return acc;
    }

    // -------- ADMIN --------
    public boolean adminLogin(String user, String pass) {
        return user.equals("Manish") && pass.equals("Manish2904");
    }

    public Collection<Account> viewAllAccounts() {
        return repo.findAll();
    }

    public double viewTotalBankBalance() {
        return repo.getTotalBankBalance();
    }
}