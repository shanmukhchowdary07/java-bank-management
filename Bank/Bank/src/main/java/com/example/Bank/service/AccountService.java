package com.example.Bank.service;



import com.example.Bank.model.Account;
import com.example.Bank.model.Transaction;
import com.example.Bank.repository.AccountRepository;
import com.example.Bank.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AccountService {
    private final AccountRepository accountRepo;
    private final TransactionRepository txnRepo;

    public AccountService(AccountRepository accountRepo, TransactionRepository txnRepo) {
        this.accountRepo = accountRepo;
        this.txnRepo = txnRepo;
    }

    private String genAccountNumber() {
        // simple account number: AC + 8 last chars of uuid
        return "AC" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }

    public Account create(Account a) {
        if (a.getAccountNumber() == null || a.getAccountNumber().isBlank()) {
            a.setAccountNumber(genAccountNumber());
        }
        if (Double.isNaN(a.getBalance())) a.setBalance(0);
        Account saved = accountRepo.save(a);
        if (saved.getBalance() > 0) {
            txnRepo.save(new Transaction(null, saved.getId(), "deposit", saved.getBalance(), null, null));
        }
        return saved;
    }

    public List<Account> getAll() { return accountRepo.findAll(); }
    public Account getOne(String id) { return accountRepo.findById(id).orElse(null); }
    public Account update(String id, Account a) { a.setId(id); return accountRepo.save(a); }
    public void delete(String id) { accountRepo.deleteById(id); }

    // deposit
    public Account deposit(String accountNumber, double amount) {
        Account acc = accountRepo.findByAccountNumber(accountNumber);
        if (acc == null) throw new IllegalArgumentException("Account not found");
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        acc.setBalance(acc.getBalance() + amount);
        accountRepo.save(acc);
        txnRepo.save(new Transaction(null, acc.getId(), "deposit", amount, null, null));
        return acc;
    }

    // withdraw
    public Account withdraw(String accountNumber, double amount) {
        Account acc = accountRepo.findByAccountNumber(accountNumber);
        if (acc == null) throw new IllegalArgumentException("Account not found");
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        if (acc.getBalance() < amount) throw new IllegalArgumentException("Insufficient balance");
        acc.setBalance(acc.getBalance() - amount);
        accountRepo.save(acc);
        txnRepo.save(new Transaction(null, acc.getId(), "withdraw", amount, null, null));
        return acc;
    }

    // transfer
    public void transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        if (fromAccountNumber.equals(toAccountNumber)) throw new IllegalArgumentException("Same account");
        Account from = accountRepo.findByAccountNumber(fromAccountNumber);
        Account to = accountRepo.findByAccountNumber(toAccountNumber);
        if (from == null || to == null) throw new IllegalArgumentException("Account not found");
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        if (from.getBalance() < amount) throw new IllegalArgumentException("Insufficient balance");
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepo.save(from);
        accountRepo.save(to);
        txnRepo.save(new Transaction(null, from.getId(), "transfer", amount, null, "to:" + to.getAccountNumber()));
        txnRepo.save(new Transaction(null, to.getId(), "transfer", amount, null, "from:" + from.getAccountNumber()));
    }
}
