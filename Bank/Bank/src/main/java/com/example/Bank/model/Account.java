package com.example.Bank.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("accounts")
public class Account {
    @Id
    private String id;
    private String customerId;   // reference to Customer.id
    private String accountNumber;
    private String type; // "savings" or "current"
    private double balance;

    public Account() {}
    public Account(String id, String customerId, String accountNumber, String type, double balance) {
        this.id = id; this.customerId = customerId; this.accountNumber = accountNumber;
        this.type = type; this.balance = balance;
    }
    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
