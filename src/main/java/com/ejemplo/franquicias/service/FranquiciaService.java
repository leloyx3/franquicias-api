package com.ejemplo.franquicias.service;

import com.ejemplo.franquicias.model.Franquicia;
import com.ejemplo.franquicias.repository.FranquiciaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

import com.ejemplo.franquicias.model.Sucursal;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.ejemplo.franquicias.model.Producto;

import com.ejemplo.franquicias.model.ProductoMayorStock;
import java.util.Comparator;

@Service
public class FranquiciaService {

    private final FranquiciaRepository repository;

    public FranquiciaService(FranquiciaRepository repository) {
        this.repository = repository;
    }

    public Franquicia crearFranquicia(String nombre) {
        Franquicia franquicia = new Franquicia();
        franquicia.nombre = nombre;

        return repository.save(franquicia);
    }

    public List<Franquicia> listarFranquicias() {
        return repository.findAll();
    }

    public Franquicia buscarFranquicia(String id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Franquicia no encontrada"
        ));
    }

    public Sucursal agregarSucursal(String franquiciaId, String nombre) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        Sucursal sucursal = new Sucursal();
        sucursal.id = UUID.randomUUID().toString();
        sucursal.nombre = nombre;

        franquicia.sucursales.add(sucursal);

        repository.save(franquicia);

        return sucursal;
    }

    public Sucursal buscarSucursal(
        Franquicia franquicia, String sucursalId) {

        for (Sucursal sucursal : franquicia.sucursales) {

            if (sucursal.id.equals(sucursalId)) {
                return sucursal;
            }
        }

        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Sucursal no encontrada"
        );
    }

    public Producto agregarProducto(
        String franquiciaId,
        String sucursalId,
        String nombre,
        int stock) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        Sucursal sucursal = buscarSucursal(franquicia, sucursalId);

        Producto producto = new Producto();
        producto.id = UUID.randomUUID().toString();
        producto.nombre = nombre;
        producto.stock = stock;

        sucursal.productos.add(producto);

        repository.save(franquicia);

        return producto;
    }

    public Producto buscarProducto(
        Sucursal sucursal, String productoId) {

        for (Producto producto : sucursal.productos) {

            if (producto.id.equals(productoId)) {
                return producto;
            }
        }

        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Producto no encontrado"
        );
    }

    public void eliminarProducto(
        String franquiciaId,
        String sucursalId,
        String productoId) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        Sucursal sucursal = buscarSucursal(franquicia, sucursalId);

        Producto producto = buscarProducto(sucursal, productoId);

        sucursal.productos.remove(producto);

        repository.save(franquicia);
    }

    public Producto modificarStock(
        String franquiciaId,
        String sucursalId,
        String productoId,
        int stock) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        Sucursal sucursal = buscarSucursal(franquicia, sucursalId);

        Producto producto = buscarProducto(sucursal, productoId);

        producto.stock = stock;

        repository.save(franquicia);

        return producto;
    }

    public List<ProductoMayorStock> obtenerMayorStock(
        String franquiciaId) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        return franquicia.sucursales.stream()
            .flatMap(sucursal -> sucursal.productos.stream()
                .max(Comparator.comparingInt(producto -> producto.stock))
                .stream()
                .map(producto -> new ProductoMayorStock(
                    sucursal.id,
                    sucursal.nombre,
                    producto.id,
                    producto.nombre,
                    producto.stock
                ))
            )
            .toList();
    }

    public Franquicia actualizarNombreFranquicia(
        String franquiciaId,
        String nombre) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        franquicia.nombre = nombre;

        return repository.save(franquicia);
    }

    public Sucursal actualizarNombreSucursal(
        String franquiciaId,
        String sucursalId,
        String nombre) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        Sucursal sucursal = buscarSucursal(franquicia, sucursalId);

        sucursal.nombre = nombre;

        repository.save(franquicia);

        return sucursal;
    }

    public Producto actualizarNombreProducto(
        String franquiciaId,
        String sucursalId,
        String productoId,
        String nombre) {

        Franquicia franquicia = buscarFranquicia(franquiciaId);

        Sucursal sucursal = buscarSucursal(franquicia, sucursalId);

        Producto producto = buscarProducto(sucursal, productoId);

        producto.nombre = nombre;

        repository.save(franquicia);

        return producto;
    }

}