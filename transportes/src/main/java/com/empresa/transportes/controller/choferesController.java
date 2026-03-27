package com.empresa.transportes.controller;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.empresa.transportes.dto.CreateChoferDto;
import com.empresa.transportes.model.Orden;
import com.empresa.transportes.model.choferes;
import com.empresa.transportes.repository.choferRepository;
import com.empresa.transportes.service.OrdenesService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/choferes")
@RequiredArgsConstructor
public class choferesController {
    private final choferRepository choferRepository;
    private final OrdenesService service;

    @PostMapping
    public ResponseEntity<choferes> crear(@RequestBody CreateChoferDto dto) {
        return ResponseEntity.ok(service.crear(dto));
    }

    @GetMapping("/activos")
    public ResponseEntity<List<choferes>> activos() {
        return ResponseEntity.ok(choferRepository.findByActivoTrue());
    }

    @PutMapping("/{ordenId}/asignar/{choferId}")
    public ResponseEntity<Orden> asignar(
            @PathVariable UUID ordenId,
            @PathVariable UUID conductorId) {

        return ResponseEntity.ok(service.asignar(ordenId, conductorId));
    }

    @PostMapping("/{id}/archivos")
    public ResponseEntity<Orden> subirArchivos(
            @PathVariable UUID id,
            @RequestParam("pdf") MultipartFile pdf,
            @RequestParam("imagen") MultipartFile imagen) throws IOException {

        return ResponseEntity.ok(service.subirArchivos(id, pdf, imagen));
    }
}