package com.example.inventory.persistence.repo;

import com.example.inventory.persistence.entity.Price;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceRepository extends JpaRepository<Price, Long> { }
