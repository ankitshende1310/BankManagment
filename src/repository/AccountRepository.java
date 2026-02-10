package repository;


import model.Account;
import java.util.Collection;

public interface AccountRepository {

    void save(Account account);

    Account findByAccountNumber(int accNo);

    Collection<Account> findAll();

    double getTotalBankBalance();
}