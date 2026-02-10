package repository;

import model.Account;
import java.util.*;

public class AccountRepositoryImpl implements AccountRepository {

    private Map<Integer, Account> database = new HashMap<>();

    @Override
    public void save(Account account) {
        database.put(account.getAccountNumber(), account);
    }

    @Override
    public Account findByAccountNumber(int accNo) {
        return database.get(accNo);
    }

    @Override
    public Collection<Account> findAll() {
        return database.values();
    }

    @Override
    public double getTotalBankBalance() {
        double sum = 0;
        for (Account acc : database.values()) {
            sum += acc.getBalance();
        }
        return sum;
    }
}