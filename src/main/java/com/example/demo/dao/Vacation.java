package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
@CrossOrigin(origins = "http://localhost:4200")
public interface Vacation extends JpaRepository<com.example.demo.entities.Vacation, Long> {
}
