package com.example.Bank.controller;


import com.example.Bank.model.Transaction;
import com.example.Bank.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {
    private final TransactionService service;
    public TransactionController(TransactionService service) { this.service = service; }

    @GetMapping("/account/{accountId}")
    public List<Transaction> forAccount(@PathVariable String accountId) {
        return service.getByAccountId(accountId);
    }
}
