package com.empresa.transportes.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.empresa.transportes.model.Orden;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, UUID>{
}
