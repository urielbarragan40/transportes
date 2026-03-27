package com.empresa.transportes.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.transportes.dto.CrearOrdenesDto;
import com.empresa.transportes.model.EstOrden;
import com.empresa.transportes.model.Orden;
import com.empresa.transportes.service.OrdenesService;

import jakarta.persistence.PostPersist;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/transportes")
@RequiredArgsConstructor
public class EntregasController {

    private final OrdenesService service;

    @PostMapping
    public ResponseEntity<Orden> crear(@Valid @RequestBody CrearOrdenesDto dto) {
        return ResponseEntity.ok(service.crear(dto));
    }

    @GetMapping("/¨{id}")
    public ResponseEntity<Orden> obtener(@PathVariable UUID id) {
        return ResponseEntity.ok(service.obtener(id));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Orden> cambiarEstado(
            @PathVariable UUID id,
            @RequestParam EstOrden estado) {

        return ResponseEntity.ok(service.cambiarEstado(id, estado));
    }
}
