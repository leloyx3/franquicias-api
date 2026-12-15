package com.ejemplo.franquicias.service;

import com.ejemplo.franquicias.model.Franquicia;
import com.ejemplo.franquicias.model.Sucursal;
import com.ejemplo.franquicias.model.Producto;
import com.ejemplo.franquicias.repository.FranquiciaRepository;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FranquiciaServiceTest {

    private final FranquiciaRepository repository =
        mock(FranquiciaRepository.class);

    private final FranquiciaService service =
        new FranquiciaService(repository);

    @Test
    void debeCrearFranquicia() {

        when(repository.save(any(Franquicia.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Franquicia resultado =
            service.crearFranquicia("Supermercado ABC");

        assertEquals("Supermercado ABC", resultado.nombre);
        assertTrue(resultado.sucursales.isEmpty());

        verify(repository).save(resultado);
    }

    @Test
    void debeAgregarSucursal() {

        Franquicia franquicia = new Franquicia();
        franquicia.id = "1";

        when(repository.findById("1"))
            .thenReturn(Optional.of(franquicia));

        Sucursal resultado =
            service.agregarSucursal("1", "Soledad");

        assertEquals("Soledad", resultado.nombre);
        assertNotNull(resultado.id);
        assertEquals(1, franquicia.sucursales.size());

        verify(repository).save(franquicia);
    }

    @Test
    void debeObtenerProductoMayorStock() {

        Franquicia franquicia = new Franquicia();

        Sucursal sucursal = new Sucursal();
        sucursal.nombre = "Soledad";

        Producto arroz = new Producto();
        arroz.nombre = "Arroz";
        arroz.stock = 120;

        Producto leche = new Producto();
        leche.nombre = "Leche";
        leche.stock = 70;

        sucursal.productos.add(arroz);
        sucursal.productos.add(leche);

        franquicia.sucursales.add(sucursal);

        when(repository.findById("1"))
            .thenReturn(Optional.of(franquicia));

        var resultado = service.obtenerMayorStock("1");

        assertEquals(1, resultado.size());
        assertEquals("Arroz", resultado.get(0).producto());
        assertEquals("Soledad", resultado.get(0).sucursal());
        assertEquals(120, resultado.get(0).stock());
    }

    @Test
    void debeGenerarErrorSiFranquiciaNoExiste() {

        when(repository.findById("999"))
            .thenReturn(Optional.empty());

        var error = assertThrows(
            ResponseStatusException.class,
            () -> service.buscarFranquicia("999")
        );

        assertEquals(404, error.getStatusCode().value());
    }
}