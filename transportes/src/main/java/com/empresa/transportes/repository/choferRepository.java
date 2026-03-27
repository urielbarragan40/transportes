package com.empresa.transportes.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.transportes.model.choferes;

public interface choferRepository extends JpaRepository<choferes, UUID>{
    List<choferes> findByActivoTrue();
}
    
