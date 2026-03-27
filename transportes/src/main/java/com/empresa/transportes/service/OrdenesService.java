package com.empresa.transportes.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.empresa.transportes.dto.CrearOrdenesDto;
import com.empresa.transportes.dto.CreateChoferDto;
import com.empresa.transportes.model.EstOrden;
import com.empresa.transportes.model.Orden;
import com.empresa.transportes.model.choferes;
import com.empresa.transportes.repository.OrdenRepository;
import com.empresa.transportes.repository.choferRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrdenesService {
    private final OrdenRepository ordenRepository;
    private final choferRepository choferRepository;

    public Orden crear(CrearOrdenesDto dto) {
        Orden orden = new Orden();
        orden.setOrigen(dto.origen());
        orden.setDestino(dto.destino());
        orden.setEstado(EstOrden.CREADA);
        orden.setFechaCreacion(LocalDateTime.now());
        return ordenRepository.save(orden);
    }

    public Orden obtener(UUID id) {
        return ordenRepository.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

    public Orden cambiarEstado(UUID id, EstOrden nuevoEstado) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        validarEstado(orden.getEstado(), nuevoEstado);

        orden.setEstado(nuevoEstado);
        orden.setFechaActualizacion(LocalDateTime.now());

        return ordenRepository.save(orden);
    }

    private void validarEstado(EstOrden actual, EstOrden nuevo) {

        if (actual == EstOrden.CREADA && nuevo == EstOrden.EN_CAMINO)
            return;
        if (actual == EstOrden.EN_CAMINO && nuevo == EstOrden.ENTREGADA)
            return;
        if (actual == EstOrden.CREADA && nuevo == EstOrden.CANCELADA)
            return;

        throw new RuntimeException("Cambio de estado inválido");
    }

    public choferes crear(CreateChoferDto dto) {
    choferes c = new choferes();
    c.setNombre(dto.nombre());
    c.setPrimerApellido(dto.primerApellido());
    c.setSegundoApellido(dto.segundoApellido());
    c.setNumeroLicencia(dto.numeroLicencia());
    c.setActivo(true);

    return choferRepository.save(c);
}

public Orden asignar(UUID ordenId, UUID choferId) {

    Orden orden = ordenRepository.findById(ordenId)
            .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

    choferes choferes = choferRepository.findById(choferId)
            .orElseThrow(() -> new RuntimeException("chofer no encontrado"));

    if (!choferes.isActivo()) {
        throw new RuntimeException("chofer inactivo");
    }

    if (orden.getEstado() != EstOrden.CREADA) {
        throw new RuntimeException("Solo se puede asignar en estado CREADA");
    }

    orden.setChofer(choferes);

    return ordenRepository.save(orden);
}

public Orden subirArchivos(UUID ordenId, MultipartFile pdf, MultipartFile imagen) throws IOException {

    Orden orden = ordenRepository.findById(ordenId)
            .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

    String carpeta = "uploads/";

    String nombrePdf = UUID.randomUUID() + "_" + pdf.getOriginalFilename();
    String nombreImagen = UUID.randomUUID() + "_" + imagen.getOriginalFilename();

    Path rutaPdf = Paths.get(carpeta + nombrePdf);
    Path rutaImagen = Paths.get(carpeta + nombreImagen);

    Files.write(rutaPdf, pdf.getBytes());
    Files.write(rutaImagen, imagen.getBytes());

    orden.setArchivoPdf(nombrePdf);
    orden.setImagen(nombreImagen);

    return ordenRepository.save(orden);
}
}
