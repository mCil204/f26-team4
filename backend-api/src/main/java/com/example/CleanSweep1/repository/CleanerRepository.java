package com.example.CleanSweep1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


import com.example.CleanSweep1.entity.Cleaner;
import com.example.CleanSweep1.entity.Customer;


public interface CleanerRepository extends JpaRepository<Cleaner, Long> {
 Optional<Cleaner> findByEmail(String email);
    boolean existsByEmail(String email);
}
