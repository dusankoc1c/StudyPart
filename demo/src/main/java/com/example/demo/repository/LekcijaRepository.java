package com.example.demo.repository;

import com.example.demo.model.Lekcija;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LekcijaRepository extends JpaRepository<Lekcija, Long> {
    // prazno za sad
}

