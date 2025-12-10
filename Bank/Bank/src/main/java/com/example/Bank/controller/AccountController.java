package com.example.Bank.controller;


import com.example.Bank.model.Account;
import com.example.Bank.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {
    private final AccountService service;
    public AccountController(AccountService service) { this.service = service; }

    @PostMapping
    public Account create(@RequestBody Account a) {
        return service.create(a);
    }

    @GetMapping
    public List<Account> all() { return service.getAll(); }

    @GetMapping("/{id}")
    public Account one(@PathVariable String id) { return service.getOne(id); }

    @PutMapping("/{id}")
    public Account update(@PathVariable String id, @RequestBody Account a) { return service.update(id, a); }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.ok().body("Deleted");
    }

    // deposit
    @PostMapping("/deposit")
    public Account deposit(@RequestParam String accNo, @RequestParam double amount) {
        return service.deposit(accNo, amount);
    }

    // withdraw
    @PostMapping("/withdraw")
    public Account withdraw(@RequestParam String accNo, @RequestParam double amount) {
        return service.withdraw(accNo, amount);
    }

    // transfer
    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestParam String from, @RequestParam String to, @RequestParam double amount) {
        service.transfer(from, to, amount);
        return ResponseEntity.ok().body("Transfer success");
    }
}

