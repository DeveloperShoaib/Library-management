package com.example.demo.repositories;

import com.example.demo.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Adminrepository extends JpaRepository<Admin, Long>{
    Admin findByUsername(String username);
    Admin findByEmail(String email);   // added so login by email works
}
