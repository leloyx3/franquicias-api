package com.ejemplo.franquicias.controller;

import com.ejemplo.franquicias.model.Franquicia;
import com.ejemplo.franquicias.service.FranquiciaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

import com.ejemplo.franquicias.model.Sucursal;

import com.ejemplo.franquicias.model.Producto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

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

    @PostMapping("/{franquiciaId}/sucursales")
    @ResponseStatus(HttpStatus.CREATED)
    public Sucursal agregarSucursal(
            @PathVariable String franquiciaId,
            @Valid @RequestBody CrearSucursalRequest datos) {

        return service.agregarSucursal(
            franquiciaId,
            datos.nombre()
        );
    }

    public record CrearSucursalRequest(
        @NotBlank String nombre
    ) {}

    @PostMapping("/{franquiciaId}/sucursales/{sucursalId}/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public Producto agregarProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @Valid @RequestBody CrearProductoRequest datos) {

        return service.agregarProducto(
            franquiciaId,
            sucursalId,
            datos.nombre(),
            datos.stock()
        );
    }

    public record CrearProductoRequest(
        @NotBlank String nombre,
        @NotNull @Min(0) Integer stock
    ) {}

}