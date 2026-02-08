package com.Stock.Stockini.repository;

import com.Stock.Stockini.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,String> {
}
