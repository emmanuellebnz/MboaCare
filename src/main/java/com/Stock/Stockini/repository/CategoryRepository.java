package com.Stock.Stockini.repository;

import com.Stock.Stockini.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoryRepository extends JpaRepository<Category,String> {

}
