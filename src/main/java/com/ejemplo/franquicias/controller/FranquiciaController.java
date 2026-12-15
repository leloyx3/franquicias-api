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

import com.ejemplo.franquicias.model.ProductoMayorStock;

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

    @DeleteMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String productoId) {

        service.eliminarProducto(
            franquiciaId,
            sucursalId,
            productoId
        );
    }

    @PatchMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/stock")
    public Producto modificarStock(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String productoId,
            @Valid @RequestBody ModificarStockRequest datos) {

        return service.modificarStock(
            franquiciaId,
            sucursalId,
            productoId,
            datos.stock()
        );
    }

    public record ModificarStockRequest(
        @NotNull @Min(0) Integer stock
    ) {}

    @GetMapping("/{franquiciaId}/mayor-stock")
    public List<ProductoMayorStock> obtenerMayorStock(
            @PathVariable String franquiciaId) {

        return service.obtenerMayorStock(franquiciaId);
    }

    public record ActualizarNombreRequest(
    @NotBlank String nombre
    ) {}

    @PatchMapping("/{franquiciaId}/nombre")
    public Franquicia actualizarNombreFranquicia(
            @PathVariable String franquiciaId,
            @Valid @RequestBody ActualizarNombreRequest datos) {

        return service.actualizarNombreFranquicia(
            franquiciaId,
            datos.nombre()
        );
    }

    @PatchMapping("/{franquiciaId}/sucursales/{sucursalId}/nombre")
    public Sucursal actualizarNombreSucursal(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @Valid @RequestBody ActualizarNombreRequest datos) {

        return service.actualizarNombreSucursal(
            franquiciaId,
            sucursalId,
            datos.nombre()
        );
    }

    @PatchMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/nombre")
    public Producto actualizarNombreProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String productoId,
            @Valid @RequestBody ActualizarNombreRequest datos) {

        return service.actualizarNombreProducto(
            franquiciaId,
            sucursalId,
            productoId,
            datos.nombre()
        );
    }

}