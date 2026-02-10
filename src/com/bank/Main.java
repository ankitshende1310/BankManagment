package com.bank;

import exception.*;
import model.Account;
import service.BankService;
import thread.PassbookPrinter;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {
            System.out.println("\n=== WELCOME TO ABC BANK MANAGEMENT SYSTEM ===");
           
            System.out.println("1. Create Account");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                // -------- CREATE ACCOUNT --------
                case 1:
                    sc.nextLine();
                    System.out.print("Account Type (savings/current/fd): ");
                    String type = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.next();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();

                    Account acc = bank.createAccount(type, name, pass, bal);
                    System.out.println("Account Created! Acc No: " +
                            acc.getAccountNumber());
                    break;

                    // -------- USER LOGIN --------
                    case 2:
                        System.out.print("Account No: ");
                        int accNo = sc.nextInt();
                        System.out.print("Password: ");
                        String pwd = sc.next();

                        Account user = bank.userLogin(accNo, pwd);
                        System.out.println("Login Successful!");

                        // USER MENU
                        boolean userSession = true;
                        while (userSession) {
                            System.out.println("\n--- USER MENU ---");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Transaction History");
                            System.out.println("5. Logout");

                            int ch = sc.nextInt();

                            switch (ch) {
                                case 1:
                                    System.out.print("Amount: ");
                                    user.deposit(sc.nextDouble());
                                    break;
                                case 2:
                                    System.out.print("Amount: ");
                                    user.withdraw(sc.nextDouble());
                                    break;
                                case 3:
                                    System.out.println("Balance: ₹" +
                                            user.getBalance());
                                    break;
                                case 4:
                                    Thread t = new PassbookPrinter(user);
                                    t.start();
                                    t.join();   
                                    break;
                                case 5:
                                    userSession = false;
                                    System.out.println("Logged out successfully");
                            }
                        }
                        break;
                    

                    // -------- ADMIN LOGIN --------
                    case 3:
                        System.out.print("Admin Username: ");
                        String au = sc.next();
                        System.out.print("Admin Password: ");
                        String ap = sc.next();

                        if (!bank.adminLogin(au, ap)) {
                            System.out.println("Invalid Admin Login");
                            break;
                        }

                        boolean adminSession = true;
                        while (adminSession) {
                            System.out.println("\n--- ADMIN MENU ---");
                            System.out.println("1. View All Accounts");
                            System.out.println("2. View Total Bank Balance");
                            System.out.println("3. Logout");

                            int a = sc.nextInt();

                            switch (a) {
                                case 1:
                                    bank.viewAllAccounts().forEach(accn ->
                                            System.out.println(
                                                accn.getAccountNumber() + " | Balance ₹" +
                                                accn.getBalance()));
                                    break;

                                case 2:
                                    System.out.println("Total Bank Balance: ₹" +
                                            bank.viewTotalBankBalance());
                                    break;

                                case 3:
                                    adminSession = false;
                                    System.out.println("Admin Logged Out");
                            }
                        }
                        break;

                    case 4:
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
