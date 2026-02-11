package repository;

import domain.Account;

import java.util.*;

public class AccountRepository  {
    private final Map<String, Account> accountByNumber = new HashMap<>();

    public void save(Account account) {
        accountByNumber.put(account.getAccountNumber(), account);
    }

    public List<Account> findAll() {
        return new ArrayList<>(accountByNumber.values());
    }

    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(accountByNumber.get(accountNumber));
    }

    public List<Account> findByCustomerId(String customerId) {
        List<Account> res = new ArrayList<>();
        for(Account c: accountByNumber.values()){
            if(c.getCustomerId().equals(customerId))
                res.add(c);
        }
        return res;
    }
}
