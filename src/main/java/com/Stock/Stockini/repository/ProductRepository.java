package com.Stock.Stockini.repository;

import com.Stock.Stockini.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,String> {
}
