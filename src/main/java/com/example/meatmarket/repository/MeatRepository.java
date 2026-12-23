package com.example.meatmarket.repository;

import com.example.meatmarket.entity.Meat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeatRepository extends JpaRepository<Meat, Long> {

}