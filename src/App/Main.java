package App;

import service.BankService;
import service.impl.BankServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankServiceImpl();
        System.out.println("-= Welcome to Console Bank =-");
        boolean run = true;
        while (run) {
            System.out.println("""
                    1> Open Account
                    2> Deposit
                    3> Withdraw
                    4> Transfer
                    5> Account Statement
                    6> List Accounts
                    7> Search Accounts by Consumer Name
                    0> Exit
                    """);
            System.out.print("CHOOSE: ");
            String choice = sc.nextLine().trim();
            System.out.println("CHOICE: " + choice);
            switch (choice) {
                case "1" -> openAccount(sc, bankService);
                case "2" -> deposit(sc, bankService);
                case "3" -> withdraw(sc, bankService);
                case "4" -> transfer(sc, bankService);
                case "5" -> statements(sc, bankService);
                case "6" -> listAccounts(sc, bankService);
                case "7" -> searchAccounts(sc, bankService);
                case "0" -> run = false;
                default -> System.out.println("Invalid choice");
            }
            System.out.println();
        }
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.print("Customer name: ");
        String name = sc.nextLine().trim();
        System.out.print("Customer email: ");
        String email = sc.nextLine().trim();
        System.out.print("Account type(SAVINGS/CURRENT): ");
        String type = sc.nextLine().trim();
        System.out.print("Initial deposit(optional): ");
        String amountStr = sc.nextLine().trim();
        if (amountStr.isBlank()) amountStr = "0";
        double initial = Double.parseDouble(amountStr);
        String accountNumber = bankService.openAccount(name, email, type);
        if (initial > 0) bankService.deposit(accountNumber, initial, "First");
        System.out.println("Account Opened: " + accountNumber);
    }

    private static void deposit(Scanner sc, BankService bankService) {
        System.out.print("Account number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.print("Amount: ");
        Double amount = Double.valueOf(sc.nextLine().trim());
        System.out.print("Add note: ");
        String note = sc.nextLine().trim();
        bankService.deposit(accountNumber, amount, note);
        System.out.println("-=:Deposited:=-");
    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.print("Account number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.print("Amount: ");
        Double amount = Double.valueOf(sc.nextLine().trim());
        bankService.withdraw(accountNumber, amount, "Withdrawal");
        System.out.println("Withdrawan");
    }

    private static void transfer(Scanner sc, BankService bankService) {
        System.out.print("From Account: ");
        String from = sc.nextLine().trim();
        System.out.print("To Account: ");
        String to = sc.nextLine().trim();
        System.out.print("Amount: ");
        Double amount = Double.valueOf(sc.nextLine().trim());
        bankService.transfer(from, to, amount, "Transfer");
    }

    private static void statements(Scanner sc, BankService bankService) {
        System.out.print("Account number: ");
        String account = sc.nextLine().trim();
        bankService.getStatement(account).forEach(t -> System.out.println(t.getTimestamp() + " | " + t.getType() + " | " + t.getAccountNumber() + " | " + t.getAmount() + " | " + t.getNote()));
    }

    private static void listAccounts(Scanner sc, BankService bankService) {
        bankService.listAccounts().forEach(a -> System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | " + a.getBalance()));
    }

    private static void searchAccounts(Scanner sc, BankService bankService) {
        System.out.print("Customer name: ");
        String q = sc.nextLine().trim();
        bankService.searchAccount(q).forEach(account -> System.out.println(account.getAccountNumber() + " | " + account.getAccountType() + " | " + account.getBalance()));
    }
}
