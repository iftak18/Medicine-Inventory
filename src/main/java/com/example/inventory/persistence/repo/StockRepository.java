package com.example.inventory.persistence.repo;

import com.example.inventory.persistence.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> { }
