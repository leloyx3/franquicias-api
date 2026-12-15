package com.ejemplo.franquicias.repository;

import com.ejemplo.franquicias.model.Franquicia;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FranquiciaRepository extends MongoRepository<Franquicia, String> {
    
}
