package com.ejemplo.franquicias.service;

import com.ejemplo.franquicias.model.Franquicia;
import com.ejemplo.franquicias.repository.FranquiciaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

import com.ejemplo.franquicias.model.Sucursal;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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
    
}