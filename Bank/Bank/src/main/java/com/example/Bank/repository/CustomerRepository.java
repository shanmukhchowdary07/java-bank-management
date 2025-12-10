package com.example.Bank.repository;


import com.example.Bank.model.customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<customer, String> {
}
