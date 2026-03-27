package com.empresa.transportes.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "choferes")
@Getter
@Setter

public class choferes {

    @Id
    @GeneratedValue
    /*indicaoor unico del conductor */
    private UUID id;
/*Datos personales*/
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String numeroLicencia;
    /*inidica si esta activo el chofer*/
    private boolean activo;
    
}
