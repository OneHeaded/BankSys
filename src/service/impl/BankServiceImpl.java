package service.impl;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundException;
import exceptions.ValidationException;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.BankService;
import util.Validation;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService {

    private final AccountRepository accountRepository = new AccountRepository();
    private final TransactionRepository transactionRepository = new TransactionRepository();
    private final CustomerRepository customerRepository = new CustomerRepository();
    private final Validation<String> validateName = name -> {
        if (name == null || name.isBlank()) throw new ValidationException("NValid name is required");
    };
    private final Validation<String> validateEmail = email -> {
        if (email == null || !email.contains("@")) throw new ValidationException("Valid email is required");
    };
    private final Validation<String> validateType = type -> {
        if (type == null || !(type.equalsIgnoreCase("SAVINGS") || type.contains("CURRENT")))
            throw new ValidationException("Type must be SAVINGS or CURRENT");
    };
    private final Validation<Double> validateAmount = amount -> {
        if (amount == null || amount < 0) throw new ValidationException("Enter a valid amount");
    };

    @Override
    public String openAccount(String name, String email, String accountType) {
        validateName.validate(name);
        validateEmail.validate(email);
        validateType.validate(accountType);
        String customerId = UUID.randomUUID().toString();
        Customer c = new Customer(name, email, accountType);
        customerRepository.save(c);
//        String accountNumber = UUID.randomUUID().toString();
        String accountNumber = getAccountNumber();
        Account account = new Account(accountNumber, accountType, 0, customerId);
        accountRepository.save(account);
        return accountNumber;
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note) {
        validateAmount.validate(amount);
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
        account.setBalance(Double.valueOf(account.getBalance() + amount));
        Transaction transaction = new Transaction(account.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.DEPOSIT);
        transactionRepository.add(transaction);

    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
        if (account.getBalance().compareTo(amount) < 0)
            throw new InsufficientFundException("Insufficient balance");
        account.setBalance(Double.valueOf(account.getBalance() - amount));
        Transaction transaction = new Transaction(account.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.WITHDRAW);
        transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String from, String to, Double amount, String note) {
        if (from.equals(to))
            throw new ValidationException("Cannot transfer to your own account");
        Account fromAcc = accountRepository.findByNumber(from)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + from));
        Account toAcc = accountRepository.findByNumber(to)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + to));
        if (fromAcc.getBalance().compareTo(amount) < 0)
            throw new InsufficientFundException("Insufficient balance");
        fromAcc.setBalance(Double.valueOf(fromAcc.getBalance() - amount));
        toAcc.setBalance(Double.valueOf(toAcc.getBalance() - amount));
        transactionRepository.add(new Transaction(fromAcc.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.TRANSFER_OUT));
        transactionRepository.add(new Transaction(toAcc.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.TRANSFER_IN));
    }

    @Override
    public List<Transaction> getStatement(String account) {
        return transactionRepository.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> searchAccount(String q) {
        String query = (q == null) ? "" : q.toLowerCase();
//        List<Account> res = new ArrayList<>();
//        for(Customer c: customerRepository.findAll()){

//            if(c.getName().toLowerCase().contains(query))
//                res.addAll(accountRepository.findByCustomerId(c.getId()));
//        }
//        res.sort(Comparator.comparing(Account::getAccountNumber));
//        return res;

        return customerRepository.findAll().stream()
                .filter(c -> c.getName().toLowerCase().contains(query))
                .flatMap(c -> accountRepository.findByCustomerId(c.getId()).stream())
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    private String getAccountNumber() {
        int temp = accountRepository.findAll().size() + 1;
        return String.format("AC%06d", temp);
    }
}
