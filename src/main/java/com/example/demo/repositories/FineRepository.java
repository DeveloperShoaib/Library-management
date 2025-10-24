package com.example.demo.repositories;

import com.example.demo.entities.Fine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FineRepository extends JpaRepository<Fine, Long> {
    // custom queries if needed
}
