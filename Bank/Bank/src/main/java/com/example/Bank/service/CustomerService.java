package com.example.Bank.service;


import com.example.Bank.model.customer;
import com.example.Bank.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;
    public CustomerService(CustomerRepository repo) { this.repo = repo; }

    public customer create(customer c) { return repo.save(c); }
    public List<customer> getAll() { return repo.findAll(); }
    public customer getOne(String id) { return repo.findById(id).orElse(null); }
    public customer update(String id, customer c) { c.setId(id); return repo.save(c); }
    public void delete(String id) { repo.deleteById(id); }
}

