package com.ejemplo.franquicias.model;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "franquicias")
public class Franquicia {
    
    @Id
    public String id;

    public String nombre;

    public List<Sucursal> sucursales = new ArrayList<>();

}
