package com.empresa.transportes.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ordenes")
@Getter
@Setter
public class Orden {

    @Id
    @GeneratedValue
    /* indicador unico que generara cada orden */
    private UUID id;

    @Enumerated(EnumType.STRING)
    private EstOrden estado;

    private String origen;
    private String destino;

    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    @ManyToOne
    private choferes chofer;

    @Column(name = "archivo_pdf")
    private String archivoPdf;

    @Column(name = "imagen")
    private String imagen;

}
