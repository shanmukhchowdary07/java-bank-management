package com.example.Bank.controller;

import com.example.Bank.model.customer;
import com.example.Bank.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) { this.service = service; }

    @PostMapping
    public customer create(@RequestBody customer c) { return service.create(c); }

    @GetMapping
    public List<customer> all() { return service.getAll(); }

    @GetMapping("/{id}")
    public customer one(@PathVariable String id) { return service.getOne(id); }

    @PutMapping("/{id}")
    public customer update(@PathVariable String id, @RequestBody customer c) { return service.update(id, c); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) { service.delete(id); }
}
