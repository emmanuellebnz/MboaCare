package com.Stock.Stockini.repository;

import com.Stock.Stockini.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
