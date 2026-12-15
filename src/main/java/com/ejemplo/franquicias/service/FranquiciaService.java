package com.ejemplo.franquicias.service;

import com.ejemplo.franquicias.model.Franquicia;
import com.ejemplo.franquicias.repository.FranquiciaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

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
}