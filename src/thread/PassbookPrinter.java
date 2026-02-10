package thread;

import model.Account;
import java.util.List;

public class PassbookPrinter extends Thread {

    private Account account;

    public PassbookPrinter(Account account) {
        this.account = account;
    }

    @Override
    public void run() {
        List<String> history = account.getPassbook();

        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n--- TRANSACTION HISTORY ---");
        for (String entry : history) {
            System.out.println(entry);
            
        }
    }
}