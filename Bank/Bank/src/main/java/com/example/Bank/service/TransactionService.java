package com.example.Bank.service;



import com.example.Bank.model.Transaction;
import com.example.Bank.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository repo;
    public TransactionService(TransactionRepository repo) { this.repo = repo; }

    public List<Transaction> getByAccountId(String accountId) {
        return repo.findByAccountIdOrderByDateDesc(accountId);
    }
}
