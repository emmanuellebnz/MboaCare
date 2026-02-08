package com.Stock.Stockini.repository;

import com.Stock.Stockini.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location,String> {
}
