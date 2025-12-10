package com.example.Bank.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document("transactions")
public class Transaction {
    @Id
    private String id;
    private String accountId;
    private String type; // deposit, withdraw, transfer
    private double amount;
    private Date date;
    private String meta; // optional json/text (e.g. toAccountNumber)

    public Transaction() { this.date = new Date(); }
    public Transaction(String id, String accountId, String type, double amount, Date date, String meta) {
        this.id = id; this.accountId = accountId; this.type = type; this.amount = amount;
        this.date = (date==null? new Date(): date); this.meta = meta;
    }
    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getMeta() { return meta; }
    public void setMeta(String meta) { this.meta = meta; }
}
