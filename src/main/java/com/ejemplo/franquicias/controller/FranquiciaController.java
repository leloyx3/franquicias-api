package com.ejemplo.franquicias.controller;

import com.ejemplo.franquicias.model.Franquicia;
import com.ejemplo.franquicias.service.FranquiciaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@RestController
@RequestMapping("/api/franquicias")
public class FranquiciaController {

    private final FranquiciaService service;

    public FranquiciaController(FranquiciaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Franquicia crearFranquicia(
            @Valid @RequestBody CrearFranquiciaRequest datos) {
        return service.crearFranquicia(datos.nombre());
    }

    @GetMapping
    public List<Franquicia> listarFranquicias() {
        return service.listarFranquicias();
    }

    public record CrearFranquiciaRequest(
        @NotBlank String nombre
    ) {}
}