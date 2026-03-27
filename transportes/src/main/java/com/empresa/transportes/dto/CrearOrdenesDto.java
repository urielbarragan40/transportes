package com.empresa.transportes.dto;

import jakarta.validation.constraints.NotBlank;

public record CrearOrdenesDto( 
    @NotBlank String origen,
    @NotBlank  String destino
)
{}



